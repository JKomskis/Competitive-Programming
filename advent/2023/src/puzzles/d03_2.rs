use std::io;

use crate::util::grid::Grid;
use crate::util::grid::Location;
use crate::util::point::Point;

fn get_number(grid: &Grid<char>, starting_location: Point) -> i32 {
    if !grid.is_valid(starting_location) || !grid.get(starting_location).unwrap().is_numeric() {
        return 0;
    }

    let mut current_location = starting_location;
    while let Some(c) = grid.get(current_location.left()) {
        if c.is_numeric() {
            current_location = current_location.left();
        } else {
            break;
        }
    }

    let mut value = 0;
    while let Some(c) = grid.get(current_location) {
        if c.is_numeric() {
            value = value * 10 + ((*c as u8) - ('0' as u8)) as i32;
            current_location = current_location.right();
        } else {
            break;
        }
    }

    value
}

pub fn solve() -> String {
    let chars = io::stdin()
        .lines()
        .map(|line| line.unwrap().chars().collect())
        .collect::<Vec<_>>();

    let mut sum = 0;
    let grid = Grid::new(chars);

    for Location { point, value: val } in &grid {
        if *val != '*' {
            continue;
        }

        let mut neighboring_numbers = Vec::new();

        let mut points_to_process = vec![point.left(), point.right()];

        if let Some(c) = grid.get(point.up()) {
            if c.is_numeric() {
                points_to_process.push(point.up());
            } else {
                points_to_process.push(point.up().left());
                points_to_process.push(point.up().right());
            }
        }

        if let Some(c) = grid.get(point.down()) {
            if c.is_numeric() {
                points_to_process.push(point.down());
            } else {
                points_to_process.push(point.down().left());
                points_to_process.push(point.down().right());
            }
        }

        for point in points_to_process {
            if let Some(c) = grid.get(point) {
                if c.is_numeric() {
                    neighboring_numbers.push(get_number(&grid, point));
                }
            }
        }

        if neighboring_numbers.len() == 2 {
            sum += neighboring_numbers[0] * neighboring_numbers[1];
        }
    }

    sum.to_string()
}
