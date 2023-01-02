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

fn next_point(map: &Vec<Vec<char>>, curr: Point, facing: Point) -> Point {
    let mut next_point = curr + facing;

    if next_point.0 < 0 || next_point.0 >= map.len() as i32
        || next_point.1 < 0 || next_point.1 >= map[0].len() as i32
        || map[next_point.0 as usize][next_point.1 as usize] == ' ' {
            next_point = curr;
            while next_point.0 >= 0 && next_point.0 < map.len() as i32
                && next_point.1 >= 0 && next_point.1 < map[0].len() as i32
                && map[next_point.0 as usize][next_point.1 as usize] != ' ' {
                next_point -= facing;
            }
            next_point += facing;
            // println!("Next: {:?}", next_point);
            return match map[next_point.0 as usize][next_point.1 as usize] {
                '.' => next_point,
                '#' => curr,
                x => panic!("Unexpected char: {}", x)
            };
        }

    match map[next_point.0 as usize][next_point.1 as usize] {
        '.' => next_point,
        '#' => curr,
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

    let directions_str = io::stdin().lines().next().unwrap().unwrap();
    let directions = parse_directions(&directions_str).unwrap().1;

    let mut curr_pos = Point(0, map[0].iter().position(|x| *x == '.').unwrap() as i32);
    let mut facing = Point(0, 1);
    // println!("{:?}, {:?}", curr_pos, facing);
    for direction in directions {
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
                    let next_point = next_point(&map, curr_pos, facing);
                    if next_point == curr_pos {
                        break;
                    }
                    curr_pos = next_point;
                }
                // println!("{:?}, {:?}", curr_pos, facing);
            }
        }
    }

    let password = ((curr_pos.0+1) * 1000) + ((curr_pos.1+1) * 4) + match facing {
        Point(0, 1) => 0,
        Point(1, 0) => 1,
        Point(0, -1) => 2,
        Point(-1, 0) => 3,
        _ => panic!("Unexpected facing")
    };

    password.to_string()
}