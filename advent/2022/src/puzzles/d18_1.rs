use nom::{
    bytes::complete::tag,
    character::complete::{digit1},
    combinator::map_res,
    IResult,
};
use std::{collections::HashSet, io, ops};

#[derive(Debug, Clone, Copy, PartialEq, Eq, PartialOrd, Ord, Hash)]
struct Point(i32, i32, i32);

impl ops::Add<Point> for Point {
    type Output = Point;

    fn add(self, rhs: Point) -> Self::Output {
        Point(self.0 + rhs.0, self.1 + rhs.1, self.2 + rhs.2)
    }
}

fn integer(s: &str) -> IResult<&str, i32> {
    map_res(digit1, |s: &str| s.parse::<i32>())(s)
}

fn parse_line(s: &str) -> IResult<&str, Point> {
    let (s, x) = integer(s)?;
    let (s, _) = tag(",")(s)?;
    let (s, y) = integer(s)?;
    let (s, _) = tag(",")(s)?;
    let (s, z) = integer(s)?;

    IResult::Ok((s, Point(x, y, z)))
}

pub fn solve() -> String {
    let points: HashSet<Point> = io::stdin().lines().map(|x| parse_line(&x.unwrap()).unwrap().1).collect();

    let neighbors = vec![
        Point(-1, 0, 0),
        Point(1, 0, 0),
        Point(0, -1, 0),
        Point(0, 1, 0),
        Point(0, 0, -1),
        Point(0, 0, 1)
    ];

    let mut total_surface_area = 0;
    for p in &points {
        for n in &neighbors {
            if !points.contains(&(*p + *n)) {
                total_surface_area += 1;
            }
        }
    }

    total_surface_area.to_string()
}
