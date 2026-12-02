use std::{cmp, collections::{HashMap, VecDeque}, io};

use crate::util::point3::Point3;

struct CoordinateCompressor {
    uncompressed_to_compressed: HashMap<i64, i64>,
    compressed_to_uncompressed: HashMap<i64, i64>
}

impl CoordinateCompressor {
    pub fn new(coordinates: Vec<i64>) -> CoordinateCompressor {
        let mut coords = coordinates;
        coords.sort();
        coords.dedup();

        let mut compressor = CoordinateCompressor{
            uncompressed_to_compressed: HashMap::new(),
            compressed_to_uncompressed: HashMap::new()
        };

        coords.iter().enumerate().for_each(|(idx, val)| {
            compressor.uncompressed_to_compressed.insert(*val, idx as i64);
            compressor.compressed_to_uncompressed.insert(idx as i64, *val);
        });

        compressor
    }

    pub fn compress(&self, val: i64) -> Option<&i64> {
        self.uncompressed_to_compressed.get(&val)
    }

    pub fn uncompress(&self, val: i64) -> Option<&i64> {
        self.compressed_to_uncompressed.get(&val)
    }

    pub fn len(&self) -> usize {
        self.uncompressed_to_compressed.len()
    }
}

pub fn solve() -> String {
    let mut points = vec![];
    for line in io::stdin().lines().map(|line| line.unwrap()) {
        let mut parts = line.split(',').map(|n| n.parse::<i64>().unwrap());
        points.push(Point3{x: parts.next().unwrap(), y: parts.next().unwrap(), z: 0});
    }

    let x_compressor = CoordinateCompressor::new(points.iter().map(|p| p.x).collect());
    let y_compressor = CoordinateCompressor::new(points.iter().map(|p| p.y).collect());

    let mut is_inside = vec![vec![false; x_compressor.len()]; y_compressor.len()];

    let compressed_points: Vec<Point3> = points.iter().map(|point| {
        Point3{x: *x_compressor.compress(point.x).unwrap(), y: *y_compressor.compress(point.y).unwrap(), z: 0}
    }).collect();

    // Set the boundary of the polygon to true
    for i in 0..compressed_points.len() {
        let next = (i + 1) % compressed_points.len();

        let a = compressed_points[i];
        let b = compressed_points[next];

        if a.x == b.x {
            for y in cmp::min(a.y, b.y)..=cmp::max(a.y, b.y) {
                is_inside[y as usize][a.x as usize] = true;
            }
        } else {
            for x in cmp::min(a.x, b.x)..=cmp::max(a.x, b.x) {
                is_inside[a.y as usize][x as usize] = true;
            }
        }
    }

    // Print grid
    // for y in 0..is_inside.len() {
    //     for x in 0..is_inside[0].len() {
    //         print!("{}", if is_inside[y as usize][x as usize] {'#'} else {'.'});
    //     }
    //     println!();
    // }

    // Find a point inside the polygon and DFS from it to fill in the rest
    // Doesn't work for the example input (adjacent ##), but does work for larger inputs
    let mut dfs_start = None;
    for y in 0..is_inside.len() {
        let mut num_transitions = if is_inside[y][0] {1} else {0};
        let mut x = 0;
        while x < is_inside[0].len()-1 {
            // Count each ".#" and "#." as a transition. If there is an odd number of them we are inside the polygon
            if (!is_inside[y][x] && is_inside[y][x+1]) || (is_inside[y][x] && !is_inside[y][x+1]) {
                num_transitions += 1;
                x += 2;
            }

            if !is_inside[y][x] && num_transitions % 2 == 1 {
                dfs_start = Some(Point3::new(x as i64, y as i64, 0));
                break;
            }

            x += 1;
        }
        if dfs_start.is_some() {
            break;
        }
    }

    // println!("DFS start: {:?}", dfs_start.unwrap());
    let dfs_start = dfs_start.unwrap();

    let neighbors = [Point3::new(-1, 0, 0), Point3::new(1, 0, 0), Point3::new(0, -1, 0), Point3::new(0, 1, 0)];
    let mut queue = VecDeque::new();
    queue.push_front(dfs_start);
    while let Some(curr) = queue.pop_front() {
        if is_inside[curr.y as usize][curr.x as usize] {
            continue;
        }
        is_inside[curr.y as usize][curr.x as usize] = true;

        for n in neighbors {
            let neighbor = curr + n;
            if !is_inside[neighbor.y as usize][neighbor.x as usize] {
                queue.push_front(neighbor);
            }
        }
    }

    // For each rectangle defined by a pair of points, check if it is fully inside the polygon
    let mut ans = 0;
    for i in 0..compressed_points.len() {
        for j in i+1..compressed_points.len() {
            let top_left = Point3::new(
                cmp::min(compressed_points[i].x, compressed_points[j].x),
                cmp::min(compressed_points[i].y, compressed_points[j].y),
                0
            );
            let bottom_right = Point3::new(
                cmp::max(compressed_points[i].x, compressed_points[j].x),
                cmp::max(compressed_points[i].y, compressed_points[j].y),
                0
            );

            let mut is_legal = true;
            for y in top_left.y..=bottom_right.y {
                for x in top_left.x..=bottom_right.x {
                    if !is_inside[y as usize][x as usize] {
                        is_legal = false;
                        break;
                    }
                }
                if !is_legal {
                    break;
                }
            }

            // If rectangle is legal, uncompress the point and calculate the real area
            if is_legal {
                let uncompressed_top_left = Point3::new(
                    *x_compressor.uncompress(top_left.x).unwrap(),
                    *y_compressor.uncompress(top_left.y).unwrap(),
                    0);
                let uncompressed_bottom_right = Point3::new(
                    *x_compressor.uncompress(bottom_right.x).unwrap(),
                    *y_compressor.uncompress(bottom_right.y).unwrap(),
                    0);
                let area = (uncompressed_bottom_right.x - uncompressed_top_left.x + 1) * (uncompressed_bottom_right.y - uncompressed_top_left.y + 1);
                ans = cmp::max(ans, area);
            }
        }
    }

    ans.to_string()
}