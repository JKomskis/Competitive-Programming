use std::vec::Vec;

use crate::util::point::Point;

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct Location<T> {
    pub point: Point,
    pub value: T,
}

pub struct Grid<T> {
    grid: Vec<Vec<T>>,
}

impl<T> Grid<T> {
    pub fn new(grid: Vec<Vec<T>>) -> Self {
        Self { grid }
    }

    pub fn rows(&self) -> usize {
        self.grid.len()
    }

    pub fn cols(&self) -> usize {
        self.grid[0].len()
    }

    pub fn get(&self, point: Point) -> Option<&T> {
        if !self.is_valid(point) {
            return None;
        }
        Some(&self.grid[point.0 as usize][point.1 as usize])
    }

    pub fn is_valid(&self, point: Point) -> bool {
        point.0 >= 0
            && point.0 < self.grid.len() as i32
            && point.1 >= 0
            && point.1 < self.grid[0].len() as i32
    }

    pub fn neighbors(&self, point: Point) -> Vec<Location<&T>> {
        let mut neighbors = Vec::new();

        let dx = [-1, 0, 1];
        let dy = [-1, 0, 1];

        for x in dx {
            for y in dy {
                if x == 0 && y == 0 {
                    continue;
                }

                let new_point = Point(point.0 + x, point.1 + y);
                if self.is_valid(new_point) {
                    neighbors.push(Location {
                        point: new_point,
                        value: &self.grid[new_point.0 as usize][new_point.1 as usize],
                    });
                }
            }
        }

        neighbors
    }
}

impl<'a, T> IntoIterator for &'a Grid<T> {
    type Item = Location<&'a T>;
    type IntoIter = GridIterator<'a, T>;

    fn into_iter(self) -> Self::IntoIter {
        GridIterator {
            grid: self,
            curr: Point(0, 0),
        }
    }
}

pub struct GridIterator<'a, T> {
    grid: &'a Grid<T>,
    curr: Point,
}

impl<'a, T> Iterator for GridIterator<'a, T> {
    type Item = Location<&'a T>;

    fn next(&mut self) -> Option<Self::Item> {
        if !self.grid.is_valid(self.curr) {
            return None;
        }

        let ret = Some(Location {
            point: self.curr,
            value: self.grid.get(self.curr).unwrap(),
        });

        self.curr = self.curr.right();
        if !self.grid.is_valid(self.curr) {
            self.curr = self.curr.down();
            self.curr.1 = 0;
        }

        ret
    }
}
