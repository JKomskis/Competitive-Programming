use nom::{
    bytes::complete::tag, character::complete::digit1, combinator::map_res, multi::separated_list0,
    IResult,
};
use std::{
    cmp::{max, min},
    collections::HashSet,
    fmt, io,
};

#[derive(Clone, Copy, PartialEq, Eq, PartialOrd, Ord, Hash)]
struct Point(i32, i32);
impl Point {
    fn down(&self) -> Point {
        Point(self.0, self.1 + 1)
    }

    fn left(&self) -> Point {
        Point(self.0 - 1, self.1)
    }

    fn right(&self) -> Point {
        Point(self.0 + 1, self.1)
    }
}

impl fmt::Debug for Point {
    fn fmt(&self, f: &mut fmt::Formatter) -> fmt::Result {
        write!(f, "({}, {})", self.0, self.1)
    }
}

#[derive(Debug)]
struct Path {
    points: Vec<Point>,
}

fn integer(s: &str) -> IResult<&str, i32> {
    map_res(digit1, |s: &str| s.parse::<i32>())(s)
}

fn point(s: &str) -> IResult<&str, Point> {
    let (s, x_coord) = integer(s)?;
    let (s, _) = tag(",")(s)?;
    let (s, y_coord) = integer(s)?;

    IResult::Ok((s, Point(x_coord, y_coord)))
}

fn path(s: &str) -> IResult<&str, Path> {
    // Get segment
    let (s, points) = separated_list0(tag(" -> "), point)(s)?;

    IResult::Ok((s, Path { points }))
}

fn point_clear(p: Point, rock: &HashSet<Point>, sand: &HashSet<Point>) -> bool {
    !rock.contains(&p) && !sand.contains(&p)
}

fn get_bounds(rock: &HashSet<Point>, sand: &HashSet<Point>) -> (Point, Point) {
    let (mut min_point, mut max_point) = (Point(1000, 0), Point(-1000, -1000));

    for r in rock {
        min_point.0 = min(min_point.0, r.0);
        min_point.1 = min(min_point.1, r.1);

        max_point.0 = max(max_point.0, r.0);
        max_point.1 = max(max_point.1, r.1);
    }

    for s in sand {
        min_point.0 = min(min_point.0, s.0);
        min_point.1 = min(min_point.1, s.1);

        max_point.0 = max(max_point.0, s.0);
        max_point.1 = max(max_point.1, s.1);
    }

    (min_point, max_point)
}

fn draw(rock: &HashSet<Point>, sand: &HashSet<Point>) {
    let (min_point, max_point) = get_bounds(rock, sand);

    for y in min_point.1..max_point.1 + 1 {
        for x in min_point.0..max_point.0 + 1 {
            let curr_point = Point(x, y);

            if rock.contains(&curr_point) {
                print!("#");
            } else if sand.contains(&curr_point) {
                print!("o")
            } else {
                print!(" ")
            }
        }
        println!();
    }
}

pub fn solve() -> String {
    let paths: Vec<Path> = io::stdin()
        .lines()
        .map(|x| path(&x.unwrap()).unwrap().1)
        .collect();

    let source = Point(500, 0);
    let mut rock = HashSet::new();
    let mut sand = HashSet::new();

    for path in paths {
        for i in 1..path.points.len() {
            let (mut p1, mut p2) = (path.points[i - 1], path.points[i]);
            if p1.0 != p2.0 {
                // Horizontal segment
                if p1.0 > p2.0 {
                    (p1, p2) = (p2, p1)
                }
                let mut curr = p1;
                while curr != p2 {
                    rock.insert(curr);
                    curr = curr.right();
                }
                rock.insert(p2);
            } else {
                // Vertical segment
                // y axis is inverted
                if p1.1 > p2.1 {
                    (p1, p2) = (p2, p1)
                }
                let mut curr = p1;
                while curr != p2 {
                    rock.insert(curr);
                    curr = curr.down();
                }
                rock.insert(p2);
            }
        }
    }

    let (min_point, max_point) = get_bounds(&rock, &sand);
    for x in (500 - 2 * (max_point.1 - min_point.1))..(500 + 2 * (max_point.1 - min_point.1)) {
        rock.insert(Point(x, max_point.1 + 2));
    }

    let mut end_condition = false;
    while !end_condition {
        let mut curr_sand = source;

        loop {
            if point_clear(curr_sand.down(), &rock, &sand) {
                curr_sand = curr_sand.down();
            } else if point_clear(curr_sand.left().down(), &rock, &sand) {
                curr_sand = curr_sand.left().down();
            } else if point_clear(curr_sand.right().down(), &rock, &sand) {
                curr_sand = curr_sand.right().down();
            } else {
                break;
            }
        }

        if curr_sand == source {
            end_condition = true;
        }

        sand.insert(curr_sand);
    }

    draw(&rock, &sand);
    sand.len().to_string()
}
