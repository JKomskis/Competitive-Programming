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
    fn below(&self) -> Point {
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
struct Segment {
    start: Point,
    end: Point,
}

impl Segment {
    fn from(p1: Point, p2: Point) -> Segment {
        if p1.0 != p2.0 {
            if p1.0 < p2.0 {
                Segment { start: p1, end: p2 }
            } else {
                Segment { start: p2, end: p1 }
            }
        } else {
            // Vertical segment
            // y axis is inverted
            if p1.1 < p2.1 {
                Segment { start: p1, end: p2 }
            } else {
                Segment { start: p2, end: p1 }
            }
        }
    }

    fn contains_point(&self, p: Point) -> bool {
        if self.start.0 != self.end.0 {
            // Horizontal segment
            self.start.0 <= p.0 && self.end.0 >= p.0 && self.start.1 == p.1
        } else {
            // Vertical segment
            self.start.0 == p.0 && self.start.1 <= p.1 && self.end.1 >= p.1
        }
    }
}

#[derive(Debug)]
struct Path {
    segments: Vec<Segment>,
}

impl Path {
    fn contains_point(&self, p: Point) -> bool {
        self.segments.iter().any(|s| s.contains_point(p))
    }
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

    let mut path = Path { segments: vec![] };
    for i in 1..points.len() {
        path.segments.push(Segment::from(points[i - 1], points[i]));
    }

    IResult::Ok((s, path))
}

fn point_clear(p: Point, paths: &Vec<Path>, sand: &HashSet<Point>) -> bool {
    paths.iter().all(|path| !path.contains_point(p)) && !sand.contains(&p)
}

fn get_bounds(paths: &Vec<Path>) -> (Point, Point) {
    let (mut min_point, mut max_point) = (Point(1000, 0), Point(-1000, -1000));

    for path in paths {
        for segment in &path.segments {
            min_point.0 = min(min_point.0, segment.start.0);
            min_point.0 = min(min_point.0, segment.end.0);
            min_point.1 = min(min_point.1, segment.start.1);
            min_point.1 = min(min_point.1, segment.end.1);

            max_point.0 = max(max_point.0, segment.start.0);
            max_point.0 = max(max_point.0, segment.end.0);
            max_point.1 = max(max_point.1, segment.start.1);
            max_point.1 = max(max_point.1, segment.end.1);
        }
    }

    (min_point, max_point)
}

fn draw(paths: &Vec<Path>, sand: &HashSet<Point>) {
    let (min_point, max_point) = get_bounds(paths);

    for y in min_point.1..max_point.1 + 1 {
        for x in min_point.0..max_point.0 + 1 {
            let curr_point = Point(x, y);

            if paths.iter().any(|path| path.contains_point(curr_point)) {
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
    let mut paths: Vec<Path> = io::stdin()
        .lines()
        .map(|x| path(&x.unwrap()).unwrap().1)
        .collect();

    let (min_point, max_point) = get_bounds(&paths);
    paths.push(Path {
        segments: vec![Segment {
            start: Point(500 - 2 * (max_point.1 - min_point.1), max_point.1 + 2),
            end: Point(500 + 2 * (max_point.1 - min_point.1), max_point.1 + 2),
        }],
    });

    let source = Point(500, 0);
    let mut sand = HashSet::new();

    while !sand.contains(&source) {
        let mut curr_sand = source;

        loop {
            if point_clear(curr_sand.below(), &paths, &sand) {
                curr_sand = curr_sand.below();
            } else if point_clear(curr_sand.left().below(), &paths, &sand) {
                curr_sand = curr_sand.left().below();
            } else if point_clear(curr_sand.right().below(), &paths, &sand) {
                curr_sand = curr_sand.right().below();
            } else {
                break;
            }
        }
        sand.insert(curr_sand);
    }

    draw(&paths, &sand);
    sand.len().to_string()
}
