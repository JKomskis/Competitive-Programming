use std::fmt::{Debug, Display};

use crate::util::point::Point;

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
        p.r >= 0 && p.r < self.grid.len() as i32 && p.c >= 0 && p.c < self.grid[0].len() as i32
    }

    pub fn get(&self, p: Point) -> Result<&T, &'static str> {
        if self.is_valid(p) {
            return Ok(&self.grid[p.r as usize][p.c as usize]);
        } else {
            return Err("Point out of range");
        }
    }

    pub fn get_mut(&mut self, p: Point) -> Result<&mut T, &'static str> {
        if self.is_valid(p) {
            return Ok(&mut self.grid[p.r as usize][p.c as usize]);
        } else {
            return Err("Point out of range");
        }
    }

    pub fn cardinal_neighbors(&self, p: Point, absolute_coordinates: bool) -> Vec<(Point, &T)> {
        let mut neighbors = Vec::new();

        for (dx, dy) in [(-1, 0), (1, 0), (0, -1), (0, 1)] {
            if !(dx == 0 && dy == 0) {
                let neighbor = Point::new(p.r + dx, p.c + dy);
                if let Ok(val) = self.get(neighbor) {
                    let neighbor_coords = if absolute_coordinates {
                        neighbor
                    } else {
                        Point::new(dx, dy)
                    };
                    neighbors.push((neighbor_coords, val));
                }
            }
        }

        return neighbors;
    }

    pub fn get_rank(&self, p: Point) -> i32 {
        if !self.is_valid(p) {
            -1
        } else {
            p.r * self.cols() + p.c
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

impl<T> Debug for Grid<T>
where
    Self: Display,
{
    fn fmt(&self, f: &mut std::fmt::Formatter<'_>) -> std::fmt::Result {
        Display::fmt(self, f)
    }
}
