use std::io::stdin;

use crate::util::grid::Grid;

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

            let mut curr_row = symmetry_start;
            let mut reflect_row = curr_row + 1;
            while curr_row >= 0 && reflect_row < grid.rows() {
                if !grid.are_rows_equal(curr_row, reflect_row) {
                    is_symmetrical = false;
                }

                curr_row -= 1;
                reflect_row += 1;
            }

            if is_symmetrical {
                row_symmetry_start = Some(symmetry_start);
            }
        }

        let mut col_symmetry_start = None;
        match row_symmetry_start {
            None => {
                for symmetry_start in 0..grid.cols() - 1 {
                    let mut is_symmetrical = true;

                    let mut curr_col = symmetry_start;
                    let mut reflect_col = curr_col + 1;
                    while curr_col >= 0 && reflect_col < grid.cols() {
                        if !grid.are_cols_equal(curr_col, reflect_col) {
                            is_symmetrical = false;
                        }

                        curr_col -= 1;
                        reflect_col += 1;
                    }

                    if is_symmetrical {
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
