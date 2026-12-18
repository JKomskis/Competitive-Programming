use std::{collections::VecDeque, io};

use crate::util::{grid::Grid, point::Point};

fn base_cost(c: char) -> i64 {
    match c {
        '|' => 2,
        '-' => 3,
        'F' => 5,
        '7' => 7,
        'L' => 11,
        'J' => 13,
        _ => 0,
    }
}

fn deduce(neighbors: &Vec<(Point, &char)>) -> Option<char> {
    let must_connect_to = neighbors
        .iter()
        .filter(|&&(point, neighbor_c)| {
            (point == Point::new(-1, 0)
                && (*neighbor_c == 'F' || *neighbor_c == '7' || *neighbor_c == '|'))
                || (point == Point::new(1, 0)
                    && (*neighbor_c == 'L' || *neighbor_c == 'J' || *neighbor_c == '|'))
                || (point == Point::new(0, -1)
                    && (*neighbor_c == 'F' || *neighbor_c == 'L' || *neighbor_c == '-'))
                || (point == Point::new(0, 1)
                    && (*neighbor_c == '7' || *neighbor_c == 'J' || *neighbor_c == '-'))
        })
        .collect::<Vec<&(Point, &char)>>();

    let may_connect_to = neighbors
        .iter()
        .filter(|&&(_, neighbor_c)| *neighbor_c == '.')
        .collect::<Vec<&(Point, &char)>>();

    assert!(
        must_connect_to.len() <= 2,
        "must_connect_to: {:?}",
        must_connect_to
    );

    if must_connect_to.len() == 2
        || (must_connect_to.len() == 1 && may_connect_to.len() == 1)
        || (must_connect_to.len() == 0 && may_connect_to.len() == 2)
    {
        let (a, b) = if must_connect_to.len() == 2 {
            (must_connect_to[0].0, must_connect_to[1].0)
        } else if must_connect_to.len() == 1 {
            (must_connect_to[0].0, may_connect_to[0].0)
        } else {
            (may_connect_to[0].0, may_connect_to[1].0)
        };

        return Some(match (a, b) {
            (Point { r: -1, c: 0 }, Point { r: 0, c: -1 }) => 'J',
            (Point { r: -1, c: 0 }, Point { r: 0, c: 1 }) => 'L',
            (Point { r: -1, c: 0 }, Point { r: 1, c: 0 }) => '|',
            (Point { r: 1, c: 0 }, Point { r: 0, c: -1 }) => '7',
            (Point { r: 1, c: 0 }, Point { r: 0, c: 1 }) => 'F',
            (Point { r: 1, c: 0 }, Point { r: -1, c: 0 }) => '|',
            (Point { r: 0, c: -1 }, Point { r: 0, c: 1 }) => '-',
            (Point { r: 0, c: -1 }, Point { r: -1, c: 0 }) => 'J',
            (Point { r: 0, c: -1 }, Point { r: 1, c: 0 }) => '7',
            (Point { r: 0, c: 1 }, Point { r: 0, c: -1 }) => '-',
            (Point { r: 0, c: 1 }, Point { r: -1, c: 0 }) => 'L',
            (Point { r: 0, c: 1 }, Point { r: 1, c: 0 }) => 'F',
            (a, b) => panic!("Unexpected state: {:?} {:?}", a, b),
        });
    } else {
        None
    }
}

pub fn solve() -> String {
    let input = io::stdin()
        .lines()
        .map(|line| line.unwrap().trim().chars().collect())
        .collect::<Vec<Vec<char>>>();
    let mut grid = Grid::new(input);

    // Initial pass: deduce and add points to re-check to queue
    let mut queue = VecDeque::new();
    for r in 0..grid.rows() {
        for c in 0..grid.cols() {
            if *grid.get(Point::new(r, c)).unwrap() != '.' {
                continue;
            }

            let neighbors = grid.cardinal_neighbors(Point { r, c }, false);
            if let Some(x) = deduce(&neighbors) {
                // println!("{},{} = {}", r, c, x);
                *grid.get_mut(Point { r, c }).unwrap() = x;

                for previous_neighbor_offset in [Point::new(-1, 0), Point::new(0, -1)] {
                    let previous_neighbor = Point::new(
                        r + previous_neighbor_offset.r,
                        c + previous_neighbor_offset.c,
                    );
                    if let Ok('.') = grid.get(previous_neighbor) {
                        queue.push_back(previous_neighbor);
                    }
                }
            }
        }
    }

    // Process queue and add neighbors as needed
    while let Some(point) = queue.pop_front() {
        let neighbors = grid.cardinal_neighbors(point, false);
        if let Some(x) = deduce(&neighbors) {
            *grid.get_mut(point).unwrap() = x;

            for neighbor_offset in [(-1, 0), (1, 0), (0, -1), (0, 1)] {
                let neighbor = Point::new(point.r + neighbor_offset.0, point.c + neighbor_offset.1);
                if let Ok('.') = grid.get(neighbor) {
                    queue.push_back(neighbor);
                }
            }
        }
    }

    // println!("{}", grid);

    // Calculate cost to print
    let mut total_cost = 0_i64;
    for r in 0..grid.rows() {
        for c in 0..grid.cols() {
            total_cost += base_cost(*grid.get(Point { r, c }).unwrap()) * (1 + r + c * 1000) as i64;
        }
    }
    total_cost.to_string()
}
