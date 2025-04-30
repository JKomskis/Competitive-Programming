use std::{
    cmp::{max, min},
    io::stdin,
};

use crate::util::grid::{Grid, Point};

pub fn solve() -> String {
    let mut ans = 0;

    let chars: Vec<Vec<char>> = stdin()
        .lines()
        .map(|line| line.unwrap().chars().collect())
        .collect();

    let grid = Grid::new(chars);

    let mut row_empty = vec![true; grid.rows() as usize];
    let mut col_empty = vec![true; grid.cols() as usize];
    let mut galaxies = Vec::new();
    for r in 0..grid.rows() {
        for c in 0..grid.cols() {
            let ch = *grid.get(Point::new(r, c)).unwrap();

            if ch == '#' {
                row_empty[r as usize] = false;
                col_empty[c as usize] = false;
                galaxies.push(Point::new(r, c));
            }
        }
    }

    for i in 0..galaxies.len() {
        for j in i + 1..galaxies.len() {
            let start_galaxy = galaxies[i];
            let end_galaxy = galaxies[j];

            let mut dist = start_galaxy.taxicab_dist(end_galaxy);
            for r in min(start_galaxy.row, end_galaxy.row)..max(start_galaxy.row, end_galaxy.row) {
                if row_empty[r as usize] {
                    dist += 1;
                }
            }

            for c in min(start_galaxy.col, end_galaxy.col)..max(start_galaxy.col, end_galaxy.col) {
                if col_empty[c as usize] {
                    dist += 1;
                }
            }

            ans += dist;
        }
    }

    ans.to_string()
}
