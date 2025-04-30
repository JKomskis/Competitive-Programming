use std::io::stdin;

use crate::util::grid::{Grid, Point};

fn get_row_differences(grid: &Grid<char>, r1: i32, r2: i32) -> i32 {
    let mut differences = 0;
    for c in 0..grid.cols() {
        if grid.get(Point::new(r1, c)).unwrap() != grid.get(Point::new(r2, c)).unwrap() {
            differences += 1;
        }
    }

    differences
}

fn get_col_differences(grid: &Grid<char>, c1: i32, c2: i32) -> i32 {
    let mut differencees = 0;
    for r in 0..grid.rows() {
        if grid.get(Point::new(r, c1)).unwrap() != grid.get(Point::new(r, c2)).unwrap() {
            differencees += 1
        }
    }

    differencees
}

pub fn solve() -> String {
    let mut ans = 0;
    let mut current_lines: Vec<Vec<char>> = vec![];
    for line in stdin().lines().map(|line| line.unwrap()) {
        if !line.is_empty() {
            current_lines.push(line.chars().collect());
            continue;
        }

        // Process grid
        let grid = Grid::new(current_lines.clone());
        let mut row_symmetry_start = None;
        for symmetry_start in 0..grid.rows() - 1 {
            let mut is_symmetrical = true;
            let mut found_smudge = false;

            let mut curr_row = symmetry_start;
            let mut reflect_row = curr_row + 1;
            while curr_row >= 0 && reflect_row < grid.rows() {
                match get_row_differences(&grid, curr_row, reflect_row) {
                    0 => {}
                    1 => {
                        if found_smudge {
                            is_symmetrical = false;
                        } else {
                            found_smudge = true;
                        }
                    }
                    _ => is_symmetrical = false,
                }

                if !is_symmetrical {
                    break;
                }

                curr_row -= 1;
                reflect_row += 1;
            }

            if is_symmetrical && found_smudge {
                row_symmetry_start = Some(symmetry_start);
            }
        }

        let mut col_symmetry_start = None;
        match row_symmetry_start {
            None => {
                for symmetry_start in 0..grid.cols() - 1 {
                    let mut is_symmetrical = true;
                    let mut found_smudge = false;

                    let mut curr_col = symmetry_start;
                    let mut reflect_col = curr_col + 1;
                    while curr_col >= 0 && reflect_col < grid.cols() {
                        match get_col_differences(&grid, curr_col, reflect_col) {
                            0 => {}
                            1 => {
                                if found_smudge {
                                    is_symmetrical = false;
                                } else {
                                    found_smudge = true;
                                }
                            }
                            _ => is_symmetrical = false,
                        }

                        if !is_symmetrical {
                            break;
                        }

                        curr_col -= 1;
                        reflect_col += 1;
                    }

                    if is_symmetrical && found_smudge {
                        col_symmetry_start = Some(symmetry_start);
                    }
                }

                let col = col_symmetry_start.unwrap() + 1;
                println!("Col symmetry: {}", col);
                ans += col;
            }
            Some(val) => {
                let row = val + 1;
                println!("Row symmetry: {}", row);
                ans += 100 * row
            }
        }

        current_lines.clear();
    }

    ans.to_string()
}
