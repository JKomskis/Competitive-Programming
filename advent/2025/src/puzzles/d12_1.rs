use std::{collections::HashSet, io, mem::swap};

type Present = [[bool; 3]; 3];

#[derive(Debug)]
struct Region {
    rows: u32,
    cols: u32,
    required_presents: Vec<u32>
}

fn rotate_right(present: Present) -> Present {
    let mut new_present = [[false; 3]; 3];
    for r in 0..present.len() {
        for c in 0..present[0].len() {
            new_present[c][present[0].len() - 1 - r] = present[r][c]
        }
    }
    new_present
}

fn flip_vectical(present: &Present) -> Present {
    let mut new_present = *present;
    for c in 0..present[0].len() {
        let temp = new_present[0][c];
        new_present[0][c] = new_present[2][c];
        new_present[2][c] = temp;
    }
    new_present
}

fn flip_horizontal(present: &Present) -> Present {
    let mut new_present = *present;
    for r in 0..present.len() {
        let temp = new_present[r][0];
        new_present[r][0] = new_present[r][2];
        new_present[r][2] = temp;
    }
    new_present
}

fn generate_permutations(present: &Present) -> Vec<Present> {
    let mut permutations = HashSet::new();

    let mut curr = *present;
    for _ in 0..4 {
        let rotated = rotate_right(curr);
        permutations.insert(rotated);

        permutations.insert(flip_vectical(&rotated));
        permutations.insert(flip_horizontal(&rotated));
        curr = rotated;
    }

    permutations.iter().map(|p| *p).collect()
}

fn try_place(grid: &mut Vec<Vec<bool>>, row: usize, col: usize, present: &Present) -> bool {
    for i in 0..3 {
        for j in 0..3 {
            if present[i][j] && grid[row+i][col+j] {
                return false;
            }
        }
    }

    for i in 0..3 {
        for j in 0..3 {
            if present[i][j] {
                grid[row+i][col+j] = true;
            }
        }
    }
    true
}

fn clear(grid: &mut Vec<Vec<bool>>, row: usize, col: usize, present: &Present) {
    for i in 0..3 {
        for j in 0..3 {
            if present[i][j] {
                grid[row+i][col+j] = false;
            }
        }
    }
}

fn presents_can_be_placed(grid: &mut Vec<Vec<bool>>, used_presents: &mut Vec<u32>, present_permutations: &Vec<Vec<Present>>, required_presents: &Vec<u32>) -> bool {
    for r in 0..grid.len()-2 {
        for c in 0..grid[0].len()-2 {
            for required_present_idx in 0..required_presents.len() {
                if used_presents[required_present_idx] < required_presents[required_present_idx] {
                    for permutation in &present_permutations[required_present_idx] {
                        if try_place(grid, r, c, permutation) {
                            used_presents[required_present_idx] += 1;
                            if used_presents.iter().zip(required_presents.iter()).all(|(a, b)| a == b) {
                                return true;
                            }
                            // println!("Placed {} at ({},{})", required_present_idx, r, c);
                            if presents_can_be_placed(grid, used_presents, present_permutations, required_presents) {
                                return true;
                            }
                            // println!("Clearing {} at ({},{})", required_present_idx, r, c);
                            clear(grid, r, c, permutation);
                            used_presents[required_present_idx] -= 1;
                        }
                    }
                }
            }
        }
    }

    false
}

fn precheck(region: &Region, presents: &Vec<Present>) -> bool {
    let total_area = region.rows * region.cols;

    let present_areas: Vec<u32> = presents.iter().map(|present| {
        let mut area = 0;
        for r in 0..present.len() {
            for c in 0..present[0].len() {
                if present[r][c] {
                    area += 1;
                }
            }
        }
        area
    }).collect();

    let mut needed_area = 0;
    for required_present_idx in 0..region.required_presents.len() {
        needed_area += region.required_presents[required_present_idx] * present_areas[required_present_idx];
    }
    needed_area < total_area
}

pub fn solve() -> String {
    let mut presents: Vec<Present> = vec![];
    let mut regions = vec![];
    let mut lines_iter = io::stdin().lines().map(|line| line.unwrap());

    while let Some(line) = lines_iter.next() {
        if line.contains(":") && !line.contains("x") {
            // Parse present
            let mut present = [[false, false, false], [false, false, false], [false, false, false]];
            for i in 0..3 {
                let present_line = lines_iter.next().unwrap();
                let mut present_line_iter = present_line.chars().map(|c| c == '#');
                present[i] = [present_line_iter.next().unwrap(), present_line_iter.next().unwrap(), present_line_iter.next().unwrap()];
            }
            presents.push(present);

            // Skip empty line
            lines_iter.next();
        }

        if line.contains(":") && line.contains("x") {
            // Parse region
            let mut parts = line
                .split(&['x', ':', ' '])
                .filter(|s| !s.trim().is_empty())
                .map(|n| n.parse::<u32>().unwrap());
            let mut rows = parts.next().unwrap();
            let mut cols = parts.next().unwrap();
            if rows < cols {
                swap(&mut rows, &mut cols);
            }
            let mut required_presents = vec![0; presents.len()];
            for i in 0..presents.len() {
                required_presents[i] = parts.next().unwrap();
            }
            regions.push(Region{rows, cols, required_presents});
        }
    }

    regions.sort_by(|a, b| {
        if a.rows != b.rows {
            a.rows.cmp(&b.rows)
        } else if a.cols != b.cols {
            a.cols.cmp(&b.cols)
        } else {
            a.required_presents.cmp(&b.required_presents)
        }
    });

    println!("{:?}", presents);
    for r in &regions {
        println!("{:?}", r);
    }

    let mut permutations = vec![];
    for present in &presents {
        permutations.push(generate_permutations(present));
    }

    let mut ans = 0;
    for region in &regions {
        if !precheck(&region, &presents) {
            // println!("Precheck failed");
            continue;
        }

        let mut grid = vec![vec![false; region.rows as usize]; region.cols as usize];
        let mut used_presents = vec![0; presents.len()];
        let legal = presents_can_be_placed(&mut grid, &mut used_presents, &permutations, &region.required_presents);
        // println!("{}", legal);
        if legal {
            ans += 1;
        }
    }

    ans.to_string()
}
