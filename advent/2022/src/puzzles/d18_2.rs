use nom::{
    bytes::complete::tag,
    character::complete::{digit1},
    combinator::map_res,
    IResult,
};
use std::{collections::{HashSet, VecDeque}, io, ops};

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
    let largest = points.iter().flat_map(|p| [p.0, p.1, p.2]).max().unwrap() + 1;

    let neighbors = vec![
        Point(-1, 0, 0),
        Point(1, 0, 0),
        Point(0, -1, 0),
        Point(0, 1, 0),
        Point(0, 0, -1),
        Point(0, 0, 1)
    ];

    let mut steam = HashSet::new();
    let mut visited = HashSet::new();
    let mut queue = VecDeque::from(vec![Point(0, 0, 0)]);
    while !queue.is_empty() {
        let curr = queue.pop_front().unwrap();

        for n in &neighbors {
            let new_point = curr + *n;
            if new_point.0 >= -1 && new_point.0 <= largest && new_point.1 >= -1 && new_point.1 <= largest && new_point.2 >= -1 && new_point.2 <= largest
                && !points.contains(&new_point) && !visited.contains(&new_point) {
                queue.push_back(new_point);
            }
            visited.insert(new_point);
        }

        steam.insert(curr);
    }

    let mut total_surface_area = 0;
    for p in &points {
        for n in &neighbors {
            if steam.contains(&(*p + *n)) {
                total_surface_area += 1;
            }
        }
    }

    total_surface_area.to_string()
}
