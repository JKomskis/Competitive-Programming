use std::{collections::{HashSet, VecDeque}, io};

use crate::util::grid::{Grid, Point};

pub fn solve() -> String {
    let grid_data: Vec<Vec<char>> = io::stdin().lines()
        .map(|line| line.unwrap().chars().collect())
        .collect();
    let grid = Grid::new(grid_data);

    let mut start_col = 0;
    for (col, val) in grid.get_row(0).unwrap().iter().enumerate() {
        if *val == 'S' {
            start_col = col;
        }
    }

    let mut ans = 0;

    let mut queue = VecDeque::new();
    queue.push_back(Point::new(0, start_col as i32));

    let mut visited = HashSet::new();

    while !queue.is_empty() {
        let p = queue.pop_front().unwrap();
        if visited.contains(&p) {
            continue;
        }

        visited.insert(p);
        match grid.get(p) {
            Ok(val) => {
                if *val == '^' {
                    let dx = vec![-1, 1];
                    for x in dx {
                        let new_point = Point::new(p.row, p.col + x);
                        if grid.is_valid(new_point) && !visited.contains(&new_point) {
                            queue.push_back(new_point);
                        }
                    }

                    ans += 1;
                } else {
                    let new_point = Point::new(p.row + 1, p.col);
                    if grid.is_valid(new_point) && !visited.contains(&new_point) {
                        queue.push_back(new_point);
                    }
                }
            },
            Err(_) => ()
        }
    }

    ans.to_string()
}
