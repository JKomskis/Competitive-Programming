use crate::util::grid::{Grid, Point};
use std::io;

pub fn solve() -> String {
    let mut ans = 0;

    let input: Vec<Vec<char>> = io::stdin()
        .lines()
        .map(|line| line.unwrap().chars().collect())
        .collect();

    let grid = Grid::new(input);
    let mut curr_number = 0;
    let mut is_part = false;
    for r in 0..grid.rows() {
        for c in 0..grid.cols() {
            let val = grid.get(Point::new(r, c)).unwrap();
            if let Some(digit_val) = val.to_digit(10) {
                curr_number = curr_number * 10 + digit_val;
                is_part = is_part
                    || grid
                        .neighbors(Point::new(r, c))
                        .iter()
                        .any(|(_, val)| !val.is_numeric() && **val != '.');
            } else {
                // println!("Found number: {}", curr_number);
                if is_part {
                    // println!("Is part");
                    ans += curr_number;
                }

                curr_number = 0;
                is_part = false;
            }
        }
    }

    ans.to_string()
}
