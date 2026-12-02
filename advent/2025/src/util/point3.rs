use std::ops::Add;

#[derive(Clone, Copy, PartialEq, Eq, PartialOrd, Ord, Hash, Debug)]
pub struct Point3 {
    pub x: i64,
    pub y: i64,
    pub z: i64
}

impl Point3 {
    pub fn new(x: i64, y: i64, z: i64) -> Point3 {
        Point3 {
            x: x,
            y: y,
            z: z
        }
    }

    pub fn euclidian_distance(&self, other: Point3) -> i64 {
        (self.x - other.x).pow(2) + (self.y - other.y).pow(2) + (self.z - other.z).pow(2)
    }
}

impl Add<Point3> for Point3 {
    type Output = Point3;

    fn add(self, rhs: Point3) -> Self::Output {
        Point3::new(self.x + rhs.x, self.y + rhs.y, self.z + rhs.z)
    }
}