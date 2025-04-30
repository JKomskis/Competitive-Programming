use std::io::stdin;

use crate::util::grid::{Grid, Point};

fn tilt(grid: &Grid<char>, dir: Point) -> Grid<char> {
    let mut new_grid = grid.clone();
    for r in 0..new_grid.rows() {
        for c in 0..new_grid.cols() {
            if *new_grid.get(Point::new(r, c)).unwrap() == 'O' {
                let mut curr_point = Point::new(r, c);
                let mut new_point = curr_point + dir;

                while let Ok(val) = new_grid.get_mut(new_point) {
                    if *val == '.' {
                        *val = 'O';
                        *new_grid.get_mut(curr_point).unwrap() = '.';

                        curr_point = new_point;
                        new_point = new_point + dir;
                    } else {
                        break;
                    }
                }
            }
        }
    }

    new_grid
}

pub fn solve() -> String {
    let mut ans = 0;
    let lines: Vec<Vec<char>> = stdin()
        .lines()
        .map(|line| line.unwrap().chars().collect())
        .collect();

    let grid = Grid::new(lines);
    let new_grid = tilt(&grid, Point::new(-1, 0));

    println!("{}", new_grid);

    for r in 0..new_grid.rows() {
        for c in 0..new_grid.cols() {
            if *new_grid.get(Point::new(r, c)).unwrap() == 'O' {
                ans += grid.rows() - r;
            }
        }
    }

    ans.to_string()
}
