use std::io;
use crate::util::grid::{Grid, Point};

pub fn solve() -> String {
    let grid_data = io::stdin().lines().map(|line| line.unwrap().chars().collect::<Vec<char>>()).collect();
    let mut grid = Grid::new(grid_data);

    let mut ans = 0;
    loop {
        let mut output_grid = grid.clone();
        for r in 0..grid.rows() {
            for c in 0..grid.cols() {
                if *grid.get(Point::new(r, c)).unwrap() == '@'
                    && grid.neighbors(Point::new(r, c)).iter().map(|neighbor| if *neighbor.1 == '@' {1} else {0}).sum::<i32>() < 4 {
                        ans += 1;
                        *output_grid.get_mut(Point::new(r, c)).unwrap() = '.';
                }
            }
        }

        if grid == output_grid {
            break;
        }
        grid = output_grid;
    }

    // println!("{}", output_grid);

    ans.to_string()
}
