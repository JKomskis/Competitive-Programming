use std::{
    collections::{HashSet, VecDeque},
    io,
};

use crate::util::{grid::Grid, point::Point};

fn get_fewest_instructions_to_shelters(region: Grid<char>) -> i64 {
    let mut robots = vec![];
    for r in 0..region.rows() {
        for c in 0..region.cols() {
            let p = Point::new(r, c);
            if *region.get(p).unwrap() == '@' {
                robots.push(p);
            }
        }
    }

    // BFS each robot to its nearest shelter
    let mut total = 0_i64;
    for robot in robots {
        let mut queue = VecDeque::from([(robot, 0)]);
        let mut visited = HashSet::new();

        while let Some((curr_point, curr_steps)) = queue.pop_front() {
            if visited.contains(&curr_point) {
                continue;
            }

            if *region.get(curr_point).unwrap() == 'S' {
                total += curr_steps;
                break;
            }

            visited.insert(curr_point);

            for (neighbor_p, neighbor_val) in region.cardinal_neighbors(curr_point, true) {
                if visited.contains(&neighbor_p) {
                    continue;
                }

                if *neighbor_val == '.' || *neighbor_val == 'S' {
                    queue.push_back((neighbor_p, curr_steps + 1));
                }
            }
        }
    }
    total
}

pub fn solve() -> String {
    let mut ans = 1_i64;
    let mut region_chars: Vec<Vec<char>> = vec![];
    for line in io::stdin().lines().map(|l| l.unwrap()) {
        if line.trim().is_empty() {
            let grid = Grid::new(region_chars);
            // println!("{}", grid);
            ans *= get_fewest_instructions_to_shelters(grid);
            region_chars = vec![];
        } else {
            region_chars.push(line.trim().chars().collect());
        }
    }

    let grid = Grid::new(region_chars);
    // println!("{}", grid);
    ans *= get_fewest_instructions_to_shelters(grid);

    ans.to_string()
}
