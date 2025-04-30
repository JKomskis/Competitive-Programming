use std::{
    fmt::Display,
    ops::{Add, Div, Sub},
};

#[derive(Copy, Clone, Debug, Eq, PartialEq, Hash)]
pub struct Point {
    pub row: i32,
    pub col: i32,
}

impl Point {
    pub fn new(r: i32, c: i32) -> Self {
        Self { row: r, col: c }
    }

    pub fn taxicab_dist(self, other: Point) -> u32 {
        (self.row - other.row).abs() as u32 + (self.col - other.col).abs() as u32
    }
}

impl Add<Point> for Point {
    type Output = Point;

    fn add(self, rhs: Point) -> Self::Output {
        Point::new(self.row + rhs.row, self.col + rhs.col)
    }
}

impl Sub<Point> for Point {
    type Output = Point;

    fn sub(self, rhs: Point) -> Self::Output {
        Point::new(self.row - rhs.row, self.col - rhs.col)
    }
}

impl Div<i32> for Point {
    type Output = Point;

    fn div(self, rhs: i32) -> Self::Output {
        Point::new(self.row / rhs, self.col / rhs)
    }
}

#[derive(Clone)]
pub struct Grid<T> {
    grid: Vec<Vec<T>>,
}

#[allow(dead_code)]
impl<T: Clone + PartialEq> Grid<T> {
    pub fn new(grid: Vec<Vec<T>>) -> Self {
        Self { grid }
    }

    pub fn new_empty(rows: i32, cols: i32, default_value: T) -> Self {
        Self {
            grid: vec![vec![default_value; cols as usize]; rows as usize],
        }
    }

    pub fn rows(&self) -> i32 {
        self.grid.len() as i32
    }

    pub fn cols(&self) -> i32 {
        self.grid[0].len() as i32
    }

    pub fn is_valid(&self, p: Point) -> bool {
        p.row >= 0
            && p.row < self.grid.len() as i32
            && p.col >= 0
            && p.col < self.grid[0].len() as i32
    }

    pub fn get(&self, p: Point) -> Result<&T, &'static str> {
        if self.is_valid(p) {
            return Ok(&self.grid[p.row as usize][p.col as usize]);
        } else {
            return Err("Point out of range");
        }
    }

    pub fn get_mut(&mut self, p: Point) -> Result<&mut T, &'static str> {
        if self.is_valid(p) {
            return Ok(&mut self.grid[p.row as usize][p.col as usize]);
        } else {
            return Err("Point out of range");
        }
    }

    pub fn neighbors(&self, p: Point) -> Vec<(Point, &T)> {
        let mut neighbors = Vec::new();

        for dx in -1..=1 {
            for dy in -1..=1 {
                if !(dx == 0 && dy == 0) {
                    let neighbor = Point::new(p.row + dx, p.col + dy);
                    if let Ok(val) = self.get(neighbor) {
                        neighbors.push((neighbor, val));
                    }
                }
            }
        }

        return neighbors;
    }

    pub fn are_rows_equal(&self, r1: i32, r2: i32) -> bool {
        for c in 0..self.cols() {
            if self.grid[r1 as usize][c as usize] != self.grid[r2 as usize][c as usize] {
                return false;
            }
        }

        true
    }

    pub fn are_cols_equal(&self, c1: i32, c2: i32) -> bool {
        for r in 0..self.rows() {
            if self.grid[r as usize][c1 as usize] != self.grid[r as usize][c2 as usize] {
                return false;
            }
        }

        true
    }
}

impl<T: std::fmt::Display + Clone + PartialEq> Display for Grid<T> {
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        for r in 0..self.rows() {
            for c in 0..self.cols() {
                write!(f, "{}", self.grid[r as usize][c as usize])?;
            }
            writeln!(f, "")?;
        }
        Ok(())
    }
}
