use crate::util::grid::{Grid, Point};
use std::{
    collections::{HashMap, HashSet},
    io,
};

pub fn solve() -> String {
    let input: Vec<Vec<char>> = io::stdin()
        .lines()
        .map(|line| line.unwrap().chars().collect())
        .collect();

    let grid = Grid::new(input);
    let mut curr_number = 0;
    let mut curr_gears = HashSet::new();
    let mut gears_to_cogs = HashMap::new();
    for r in 0..grid.rows() {
        for c in 0..grid.cols() {
            let val = grid.get(Point::new(r, c)).unwrap();
            if let Some(digit_val) = val.to_digit(10) {
                curr_number = curr_number * 10 + digit_val;

                curr_gears.extend(
                    grid.neighbors(Point::new(r, c))
                        .iter()
                        .filter(|(_, &val)| val == '*')
                        .map(|&(point, _)| point),
                );
            } else {
                // println!("Found number: {}", curr_number);
                for gear in &curr_gears {
                    if !gears_to_cogs.contains_key(gear) {
                        gears_to_cogs.insert(*gear, vec![curr_number]);
                    } else {
                        gears_to_cogs.get_mut(gear).unwrap().push(curr_number);
                    }
                }

                curr_number = 0;
                curr_gears.clear();
            }
        }
    }

    gears_to_cogs
        .values()
        .filter(|vec| vec.len() == 2)
        .map(|vec| vec[0] * vec[1])
        .reduce(|acc, val| acc + val)
        .unwrap()
        .to_string()
}
