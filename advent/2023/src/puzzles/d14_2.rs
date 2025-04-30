use std::{cmp::max, collections::HashMap, io::stdin};

use crate::util::grid::{Grid, Point};

fn tilt(grid: &Grid<char>, dir: Point) -> Grid<char> {
    let mut new_grid = grid.clone();

    let (start_row, end_row, row_step, start_col, end_col, col_step) = match dir {
        Point { row: -1, col: 0 } => (0, new_grid.rows(), 1, 0, new_grid.cols(), 1),
        Point { row: 1, col: 0 } => (new_grid.rows() - 1, -1, -1, 0, new_grid.cols(), 1),
        Point { row: 0, col: -1 } => (0, new_grid.rows(), 1, 0, new_grid.cols(), 1),
        Point { row: 0, col: 1 } => (0, new_grid.rows(), 1, new_grid.cols() - 1, -1, -1),
        x => panic!("Unexpected point: {:?}", x),
    };

    let mut r = start_row;
    while r != end_row {
        let mut c = start_col;
        while c != end_col {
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

            c += col_step;
        }
        r += row_step;
    }

    new_grid
}

fn get_load(grid: &Grid<char>) -> i32 {
    let mut load = 0;

    for r in 0..grid.rows() {
        for c in 0..grid.cols() {
            if *grid.get(Point::new(r, c)).unwrap() == 'O' {
                load += grid.rows() - r;
            }
        }
    }

    load
}

pub fn solve() -> String {
    for i in 10..0 {
        print!("{}", i);
    }
    let lines: Vec<Vec<char>> = stdin()
        .lines()
        .map(|line| line.unwrap().chars().collect())
        .collect();

    let mut grid = Grid::new(lines);
    let mut loads = vec![];

    for _cycle in 0..500 {
        let north_grid = tilt(&grid, Point::new(-1, 0));
        // println!("{}\n", north_grid);
        let west_grid = tilt(&north_grid, Point::new(0, -1));
        // println!("{}\n", west_grid);
        let south_grid = tilt(&west_grid, Point::new(1, 0));
        // println!("{}\n", south_grid);
        let east_grid = tilt(&south_grid, Point::new(0, 1));
        // println!("{}\n", east_grid);

        let curr_load = get_load(&east_grid);

        // println!("Cycle {}: {}", cycle, curr_load);

        // if curr_load == last_load {
        //     break;
        // }

        grid = east_grid;
        loads.push(curr_load);
    }

    // Doesn't always work but good enough for this scenario
    let mut cycle_length = 0;
    let mut last_occurrence = HashMap::new();
    for (idx, load) in loads.iter().enumerate() {
        if let Some(val) = last_occurrence.get(&load) {
            cycle_length = max(cycle_length, idx - val);
        }

        last_occurrence.insert(load, idx);
    }

    println!("Cycle length: {}", cycle_length);

    let target_cycle = 1000000000;
    let lower_bound_cycle = 250;
    let offset = target_cycle % cycle_length;
    let load_cycle =
        cycle_length * (lower_bound_cycle as f64 / cycle_length as f64).ceil() as usize + offset
            - 1;

    println!("Cycle {}: {}", load_cycle, loads[load_cycle]);

    loads[load_cycle].to_string()
}

// 94565 too low
