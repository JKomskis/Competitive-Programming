use std::ops;

#[derive(Debug, Copy, Clone, PartialEq, Eq, PartialOrd, Ord, Hash)]
pub struct Point {
    pub r: i32,
    pub c: i32,
}

impl Point {
    pub fn new(r: i32, c: i32) -> Point {
        Point { r, c }
    }

    pub const DOWN: Point = Point { r: 1, c: 0 };
    pub const UP: Point = Point { r: -1, c: 0 };
    pub const LEFT: Point = Point { r: 0, c: -1 };
    pub const RIGHT: Point = Point { r: 0, c: 1 };
}

impl ops::Add<Point> for Point {
    type Output = Point;

    fn add(self, rhs: Point) -> Self::Output {
        Point::new(self.r + rhs.r, self.c + rhs.c)
    }
}

impl ops::Sub<Point> for Point {
    type Output = Point;

    fn sub(self, rhs: Point) -> Self::Output {
        Point::new(self.r - rhs.r, self.c - rhs.c)
    }
}

impl ops::Mul<Point> for Point {
    type Output = Point;

    fn mul(self, rhs: Point) -> Self::Output {
        Point::new(self.r * rhs.r, self.c * rhs.c)
    }
}

impl ops::Mul<i32> for Point {
    type Output = Point;

    fn mul(self, rhs: i32) -> Self::Output {
        Point::new(self.r * rhs, self.c * rhs)
    }
}
