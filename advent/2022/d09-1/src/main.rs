use std::cmp::Ordering;
use std::collections::HashSet;
use std::io;
use std::ops;

#[derive(Debug, Clone, Copy, PartialEq, Eq, Hash)]
struct Point(i32, i32);

impl Point {
    fn touching(&self, other: Point) -> bool {
        ((self.0 - other.0).abs() <= 1) && ((self.1 - other.1).abs() <= 1)
    }
}

impl ops::Add<Point> for Point {
    type Output = Point;

    fn add(self, rhs: Point) -> Self::Output {
        Point(self.0 + rhs.0, self.1 + rhs.1)
    }
}

impl ops::Sub<Point> for Point {
    type Output = Point;

    fn sub(self, rhs: Point) -> Self::Output {
        Point(self.0 - rhs.0, self.1 - rhs.1)
    }
}

fn main() {
    let (mut head, mut tail) = (Point(0, 0), Point(0, 0));
    let mut tail_history = HashSet::new();
    tail_history.insert(tail);
    for line in io::stdin().lines().map(|x| x.unwrap()) {
        let mut words = line.split_ascii_whitespace();
        let dir = words.next().unwrap().chars().next().unwrap();
        let dist = words.next().unwrap().parse::<u32>().unwrap();

        let delta = match dir {
            'L' => Point(0, -1),
            'R' => Point(0, 1),
            'U' => Point(-1, 0),
            'D' => Point(1, 0),
            _ => panic!("Unknown direction: {}", dir),
        };
        // println!("{} {}", dir, dist);
        for _i in 0..dist {
            head = head + delta;
            if !head.touching(tail) {
                let diff = head - tail;
                match diff.0.cmp(&0) {
                    Ordering::Less => tail.0 -= 1,
                    Ordering::Greater => tail.0 += 1,
                    Ordering::Equal => (),
                }
                match diff.1.cmp(&0) {
                    Ordering::Less => tail.1 -= 1,
                    Ordering::Greater => tail.1 += 1,
                    Ordering::Equal => (),
                }
            }
            // println!("Head: {:?}, Tail: {:?}", head, tail);
            tail_history.insert(tail);
        }
    }

    println!("Answer to part 1: {}", tail_history.len());
}
