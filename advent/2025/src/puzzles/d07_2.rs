use std::io;

use crate::util::grid::{Grid, Point};

pub fn find_num_paths(grid: &Grid<char>, num_paths: &Grid<u64>, start: Point) -> u64 {
    let mut total_paths = 0;

    let dx = vec![-1 ,1];
    for x in dx {
        let mut curr_point = Point::new(start.row, start.col + x);
        while let Ok(val) = grid.get(curr_point) {
            match *val {
                '.' => {
                    curr_point = Point::new(curr_point.row+1, curr_point.col);
                },
                '^' => {
                    total_paths += num_paths.get(curr_point).unwrap();
                    break;
                },
                x => panic!("Unexpected character: {}", x)
            }
        }

        if grid.get(curr_point).is_err() {
            total_paths += 1;
        }
    }

    total_paths
}

pub fn solve() -> String {
    let grid_data: Vec<Vec<char>> = io::stdin().lines()
        .map(|line| line.unwrap().chars().collect())
        .collect();
    let grid = Grid::new(grid_data);

    let mut ans = 0;

    let mut num_paths = Grid::new_empty(grid.rows(), grid.cols(), 0_u64);

    for r in (0..grid.rows()).rev() {
        for c in 0..grid.cols() {
            let point = Point::new(r, c);
            match grid.get(point) {
                Ok('^') => {
                    *num_paths.get_mut(point).unwrap() = find_num_paths(&grid, &num_paths, point);
                },
                Ok('S') => {
                    *num_paths.get_mut(point).unwrap() = find_num_paths(&grid, &num_paths, point);
                    ans = *num_paths.get(point).unwrap();
                },
                _ => ()
            }
        }
    }
    ans.to_string()
}
