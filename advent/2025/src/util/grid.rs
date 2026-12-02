use std::{
    fmt::Display,
    ops::{Add, Div, Mul, Sub},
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

impl Mul<i32> for Point {
    type Output = Point;

    fn mul(self, rhs: i32) -> Self::Output {
        Point::new(self.row * rhs, self.col * rhs)
    }
}

impl Div<i32> for Point {
    type Output = Point;

    fn div(self, rhs: i32) -> Self::Output {
        Point::new(self.row / rhs, self.col / rhs)
    }
}

#[derive(Copy, Clone, Debug, Eq, PartialEq, Hash)]
pub struct Point64 {
    pub row: i64,
    pub col: i64,
}

impl Point64 {
    pub fn new(r: i64, c: i64) -> Self {
        Self { row: r, col: c }
    }

    // pub fn taxicab_dist(self, other: Point64) -> u64 {
    //     (self.row - other.row).abs() as u64 + (self.col - other.col).abs() as u64
    // }
}

impl Add<Point64> for Point64 {
    type Output = Point64;

    fn add(self, rhs: Point64) -> Self::Output {
        Point64::new(self.row + rhs.row, self.col + rhs.col)
    }
}

impl Sub<Point64> for Point64 {
    type Output = Point64;

    fn sub(self, rhs: Point64) -> Self::Output {
        Point64::new(self.row - rhs.row, self.col - rhs.col)
    }
}

impl Mul<i64> for Point64 {
    type Output = Point64;

    fn mul(self, rhs: i64) -> Self::Output {
        Point64::new(self.row * rhs, self.col * rhs)
    }
}

impl Div<i64> for Point64 {
    type Output = Point64;

    fn div(self, rhs: i64) -> Self::Output {
        Point64::new(self.row / rhs, self.col / rhs)
    }
}

#[derive(Clone, PartialEq, Eq)]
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

    pub fn transpose(&self) -> Grid<T> {
        let mut transposed = Grid::new_empty(self.cols(), self.rows(), self.get(Point::new(0, 0)).unwrap().clone());
        for r in 0..self.rows() {
            for c in 0..self.cols() {
                *transposed.get_mut(Point::new(c, r)).unwrap() = self.get(Point::new(r, c)).unwrap().clone();
            }
        }
        transposed
    }

    pub fn get_row(&self, r: i32) -> Result<&Vec<T>, &'static str> {
        if r >= 0 && r < self.rows() {
            return Ok(&self.grid[r as usize]);
        } else {
            return Err("Row out of range");
        }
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
