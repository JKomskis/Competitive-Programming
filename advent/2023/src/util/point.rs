#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct Point(pub i32, pub i32);

impl Point {
    pub fn new(r: i32, c: i32) -> Self {
        Self(r, c)
    }

    pub fn up(&self) -> Self {
        Self(self.0 - 1, self.1)
    }

    pub fn down(&self) -> Self {
        Self(self.0 + 1, self.1)
    }

    pub fn left(&self) -> Self {
        Self(self.0, self.1 - 1)
    }

    pub fn right(&self) -> Self {
        Self(self.0, self.1 + 1)
    }
}
