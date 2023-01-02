use nom::{
    bytes::complete::tag,
    character::complete::digit1,
    combinator::{map_res, opt},
    sequence::tuple,
    IResult,
};
use std::{cmp::max, ops::Bound::*};
use std::{collections::BTreeMap, fmt, io, num::ParseIntError};

#[derive(Clone, Copy, PartialEq, Eq, PartialOrd, Ord, Hash)]
struct Point(i64, i64);

impl fmt::Debug for Point {
    fn fmt(&self, f: &mut fmt::Formatter) -> fmt::Result {
        write!(f, "({}, {})", self.0, self.1)
    }
}

impl Point {
    fn dist(&self, other: Point) -> u64 {
        ((self.0 - other.0).abs() + (self.1 - other.1).abs())
            .try_into()
            .unwrap()
    }
}

#[derive(Debug, Clone, Copy, PartialEq, Eq, PartialOrd, Ord)]
struct Sensor {
    loc: Point,
    beacon: Point,
}

impl Sensor {
    fn dist(&self) -> u64 {
        self.loc.dist(self.beacon)
    }
}

#[derive(Debug)]
struct RangeList {
    ranges: BTreeMap<i64, i64>,
}

impl RangeList {
    fn new() -> RangeList {
        RangeList {
            ranges: BTreeMap::new(),
        }
    }

    fn insert(&mut self, mut new_range: (i64, i64)) {
        // inspired by https://leetcode.com/problems/range-module/solutions/108910/java-treemap/?orderBy=most_votes
        println!("Inserting: {:?}", new_range);
        let left_lower_bound = self
            .ranges
            .range((Unbounded, Included(new_range.0)))
            .map(|(x, y)| (*x, *y))
            .next_back();
        let right_lower_bound = self
            .ranges
            .range((Unbounded, Included(new_range.1)))
            .map(|(x, y)| (*x, *y))
            .next_back();

        match (left_lower_bound, right_lower_bound) {
            (None, None) => (),
            (Some(llb), Some(rlb)) => {
                if llb.1 >= new_range.0 {
                    new_range.0 = llb.0;
                }
                new_range.1 = max(new_range.1, rlb.1);
            }
            (None, Some(rlb)) => {
                new_range.1 = max(new_range.1, rlb.1);
            }
            (Some(_), None) => panic!("Lower bound for either left or right but not both."),
        }

        self.ranges.insert(new_range.0, new_range.1);

        // clean up intermediate ranges
        self.ranges
            .retain(|x, _| x <= &new_range.0 || &new_range.1 < x);
        println!("Ranges: {:?}", self.ranges);
    }

    fn sum(&self) -> i64 {
        let mut sum = 0i64;
        for r in &self.ranges {
            sum += r.1 - r.0;
        }
        sum
    }
}

fn integer(s: &str) -> IResult<&str, i64> {
    map_res(
        tuple((opt(tag("-")), digit1)),
        |(sign, val): (Option<&str>, &str)| {
            let parsed = val.parse::<i64>()?;
            match sign {
                Some(_) => Ok::<i64, ParseIntError>(-parsed),
                None => Ok(parsed),
            }
        },
    )(s)
}

fn point(s: &str) -> IResult<&str, Point> {
    let (s, _) = tag("x=")(s)?;
    let (s, x_coord) = integer(s)?;
    let (s, _) = tag(", y=")(s)?;
    let (s, y_coord) = integer(s)?;

    IResult::Ok((s, Point(x_coord, y_coord)))
}

fn sensor(s: &str) -> IResult<&str, Sensor> {
    let (s, _) = tag("Sensor at ")(s)?;
    let (s, sensor_point) = point(s)?;
    let (s, _) = tag(": closest beacon is at ")(s)?;
    let (s, beacon_point) = point(s)?;

    IResult::Ok((
        s,
        Sensor {
            loc: sensor_point,
            beacon: beacon_point,
        },
    ))
}

pub fn solve() -> String {
    let sensors: Vec<Sensor> = io::stdin()
        .lines()
        .map(|x| sensor(&x.unwrap()).unwrap().1)
        .collect();

    //let line: i64 = 10;
    let line: i64 = 2000000;
    let mut ranges = RangeList::new();
    for sensor in sensors {
        let dist_from_line = (sensor.loc.1 - line).abs();
        let dist_from_beacon = sensor.dist() as i64;
        let horizontal_range = dist_from_beacon - dist_from_line;
        // println!("{:?} {}", sensor, horizontal_range);
        if horizontal_range > 0 {
            ranges.insert((
                sensor.loc.0 - horizontal_range,
                sensor.loc.0 + horizontal_range,
            ));
        }
    }

    println!("{:?}", ranges);

    ranges.sum().to_string()
}
