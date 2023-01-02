use nom::{
    character::complete::{digit1, anychar},
    combinator::map_res,
    IResult, branch::alt, multi::many0,
};
use std::{io, ops};

#[derive(Debug, Clone, Copy, PartialEq, Eq, PartialOrd, Ord)]
struct Point(i32, i32);

impl ops::Add<Point> for Point {
    type Output = Point;

    fn add(self, rhs: Point) -> Self::Output {
        Point(self.0 + rhs.0, self.1 + rhs.1)
    }
}

impl ops::AddAssign for Point {
    fn add_assign(&mut self, rhs: Self) {
        self.0 += rhs.0;
        self.1 += rhs.1;
    }
}

impl ops::Sub<Point> for Point {
    type Output = Point;

    fn sub(self, rhs: Point) -> Self::Output {
        Point(self.0 - rhs.0, self.1 - rhs.1)
    }
}

impl ops::SubAssign for Point {
    fn sub_assign(&mut self, rhs: Self) {
        self.0 -= rhs.0;
        self.1 -= rhs.1;
    }
}

impl ops::Mul<i32> for Point {
    type Output = Point;

    fn mul(self, rhs: i32) -> Self::Output {
        Point(self.0 * rhs, self.1 * rhs)
    }
}

impl Point {
    fn unit(&self) -> Point {

        Point(if self.0 == 0 { 0 } else { self.0 / self.0.abs() },
              if self.1 == 0 { 0 } else { self.1 / self.1.abs() })
    }

    fn dist(&self, other: &Point) -> u32 {
        ((self.0 - other.0).abs() + (self.1 - other.1).abs()) as u32
    }
}

#[derive(Debug)]
enum Direction {
    Forward(i32),
    TurnLeft(),
    TurnRight()
}

fn integer(s: &str) -> IResult<&str, u32> {
    map_res(digit1, |s: &str| s.parse::<u32>())(s)
}

fn parse_forward_direction(s: &str) -> IResult<&str, Direction> {
    let (s, val) = integer(s)?;
    IResult::Ok((s, Direction::Forward(val as i32)))
}

fn parse_turn_direction(s: &str) -> IResult<&str, Direction> {
    let (s, dir) = anychar(s)?;
    let direction = match dir {
        'L' => Direction::TurnLeft(),
        'R' => Direction::TurnRight(),
        x => panic!("Unexpected character {}", x)
    };
    IResult::Ok((s, direction))
}

fn parse_direction(s: &str) -> IResult<&str, Direction> {
    alt((parse_forward_direction, parse_turn_direction))(s)
}

fn parse_directions(s: &str) -> IResult<&str, Vec<Direction>> {
    many0(parse_direction)(s)
}

fn between(curr: Point, lower: Point, upper: Point) -> bool {
    if curr.0 == lower.0 && lower.1 <= curr.1 && curr.1 <= upper.1 {
        return true;
    }
    if curr.1 == lower.1 && lower.0 <= curr.0 && curr.0 <= upper.0 {
        return true;
    }
    false
}

fn next_point(map: &Vec<Vec<char>>, mapping: &Vec<(Point, Point, Point, Point, Point, Point)>, curr: Point, facing: Point) -> (Point, Point) {
    println!("Next_Point: Curr: {:?}, Facing: {:?}", curr, facing);
    for entry in mapping {
        if between(curr, entry.0, entry.1) && facing == entry.2 {
            let dist = curr.dist(&entry.0);
            let next_point = entry.3 + (entry.4 - entry.3).unit()*dist as i32;
            return match map[next_point.0 as usize][next_point.1 as usize] {
                '#' => (curr, facing),
                '.' => {
                    println!("Jumping to {:?} {:?}", next_point, entry.5);
                    (next_point, entry.5)
                },
                x => panic!("Unexpected character {}", x)
            }
            
        }
    }

    let next_point = curr + facing;

    match map[next_point.0 as usize][next_point.1 as usize] {
        '.' => (next_point, facing),
        '#' => (curr, facing),
        x => panic!("Unexpected character {}", x)
    }
}

pub fn solve() -> String {
    let mut map = vec![];
    for line in io::stdin().lines().map(|x| x.unwrap()) {
        let line_vec: Vec<char> = line.chars().collect();
        if line_vec.is_empty() {
            break;
        }
        map.push(line_vec);
    }

    // let mapping = vec![
    //     (Point(4, 11), Point(7, 11), Point(0, 1), Point(8, 15), Point(8, 12), Point(1, 0)), // bottom to right
    //     (Point(8, 12), Point(8, 15), Point(-1, 0), Point(7, 11), Point(4, 11), Point(0, -1)),
    //     (Point(4, 4), Point(4, 7), Point(-1, 0), Point(0, 8), Point(3, 8), Point(0, 1)), // up to left
    //     (Point(0, 8), Point(3, 8), Point(0, -1), Point(4, 4), Point(4, 7), Point(1, 0)),
    //     (Point(0, 8), Point(0, 11), Point(-1, 0), Point(4, 3), Point(4, 0), Point(1, 0)), // up to top
    //     (Point(4, 0), Point(4, 3), Point(-1, 0), Point(0, 11), Point(0, 8), Point(1, 0)),
    //     (Point(0, 11), Point(3, 11), Point(0, 1), Point(8, 15), Point(11, 15), Point(0, -1)), // up to right
    //     (Point(8, 15), Point(11, 15), Point(0, 1), Point(0, 11), Point(3, 11), Point(0, -1)),
    //     (Point(4, 0), Point(7, 0), Point(0, -1), Point(11, 15), Point(11, 12), Point(-1, 0)), // top to right
    //     (Point(11, 12), Point(11, 15), Point(1, 0), Point(7, 0), Point(4, 0), Point(0, 1)),
    //     (Point(7, 0), Point(7, 3), Point(1, 0), Point(11, 11), Point(11, 8), Point(-1, 0)), // top to down
    //     (Point(11, 8), Point(11, 11), Point(1, 0), Point(7, 3), Point(7, 0), Point(-1, 0)),
    //     (Point(7, 4), Point(7, 7), Point(1, 0), Point(11, 8), Point(8, 8), Point(0, 1)), // left to down
    //     (Point(8, 8), Point(11, 8), Point(0 ,-1), Point(7, 7), Point(7, 4), Point(-1, 0))
    // ];
    let mapping = vec![
        (Point(0, 50), Point(49, 50), Point(0, -1), Point(149, 0), Point(100, 0), Point(0, 1)), // up to left
        (Point(100, 0), Point(149, 0), Point(0, -1), Point(49, 50), Point(0, 50), Point(0, 1)),
        (Point(0, 50), Point(0, 99), Point(-1, 0), Point(150, 0), Point(199, 0), Point(0, 1)), // up to top
        (Point(150, 0), Point(199, 0), Point(0, -1), Point(0, 50), Point(0, 99), Point(1, 0)),
        (Point(0, 100), Point(0, 149), Point(-1, 0), Point(199, 0), Point(199, 49), Point(-1, 0)), // right to top
        (Point(199, 0), Point(199, 49), Point(1, 0), Point(0, 100), Point(0, 149), Point(1, 0)),
        (Point(0, 149), Point(49, 149), Point(0, 1), Point(149, 99), Point(100, 99), Point(0, -1)), // right to down
        (Point(100, 99), Point(149, 99), Point(0, 1), Point(49, 149), Point(0, 149), Point(0, -1)),
        (Point(49, 100), Point(49, 149), Point(1, 0), Point(50, 99), Point(99, 99), Point(0, -1)), // right to bottom
        (Point(50, 99), Point(99, 99), Point(0, 1), Point(49, 100), Point(49, 149), Point(-1, 0)),
        (Point(50, 50), Point(99, 50), Point(0, -1), Point(100, 0), Point(100, 49), Point(1, 0)), // bottom to left
        (Point(100, 0), Point(100, 49), Point(-1, 0), Point(50, 50), Point(99, 50), Point(0, 1)),
        (Point(149, 50), Point(149, 99), Point(1, 0), Point(150, 49), Point(199, 49), Point(0, -1)), // down to top
        (Point(150, 49), Point(199, 49), Point(0, 1), Point(149, 50), Point(149, 99), Point(-1, 0))
    ];

    let directions_str = io::stdin().lines().next().unwrap().unwrap();
    let directions = parse_directions(&directions_str).unwrap().1;

    let mut curr_pos = Point(0, map[0].iter().position(|x| *x == '.').unwrap() as i32);
    let mut facing = Point(0, 1);
    // println!("{:?}, {:?}", curr_pos, facing);
    for direction in directions {
        println!("{:?}", direction);
        match direction {
            Direction::TurnLeft() => facing = match facing {
                Point(0, 1) => Point(-1, 0),
                Point(-1, 0) => Point(0, -1),
                Point(0, -1) => Point(1, 0),
                Point(1, 0) => Point(0, 1),
                _ => panic!("Unexpected facing")
            },
            Direction::TurnRight() => facing = match facing {
                Point(0, 1) => Point(1, 0),
                Point(1, 0) => Point(0, -1),
                Point(0, -1) => Point(-1, 0),
                Point(-1, 0) => Point(0, 1),
                _ => panic!("Unexpected facing")
            },
            Direction::Forward(amt) => {
                for _ in 0..amt {
                    let entry = next_point(&map, &mapping, curr_pos, facing);
                    let next_point = entry.0;
                    facing = entry.1;
                    if next_point == curr_pos {
                        break;
                    }
                    curr_pos = next_point;
                }
                // println!("{:?}, {:?}", curr_pos, facing);
            }
        }
    }

    println!("Last point: {:?}, facing: {:?}", curr_pos, facing);

    let password = ((curr_pos.0+1) * 1000) + ((curr_pos.1+1) * 4) + match facing {
        Point(0, 1) => 0,
        Point(1, 0) => 1,
        Point(0, -1) => 2,
        Point(-1, 0) => 3,
        _ => panic!("Unexpected facing")
    };

    password.to_string()
}