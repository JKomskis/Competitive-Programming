use std::io;

use crate::util::grid::Grid;
use crate::util::grid::Location;

fn is_symbol(c: char) -> bool {
    !c.is_numeric() && c != '.'
}

pub fn solve() -> String {
    let chars = io::stdin()
        .lines()
        .map(|line| line.unwrap().chars().collect())
        .collect::<Vec<_>>();

    let mut sum = 0;
    let grid = Grid::new(chars);

    let mut curr_part = 0;
    let mut include_part = false;
    for Location { point, value: val } in &grid {
        if *val >= '0' && *val <= '9' {
            curr_part = curr_part * 10 + ((*val as u8) - ('0' as u8)) as u32;
            if grid.neighbors(point).iter().any(|c| is_symbol(*c.value)) {
                include_part = true;
            }
        }

        if *val < '0' || *val > '9' || point.1 == grid.cols() as i32 - 1 {
            if include_part {
                // println!("{}", curr_part);
                sum += curr_part;
            }

            curr_part = 0;
            include_part = false;
        }
    }

    sum.to_string()
}
