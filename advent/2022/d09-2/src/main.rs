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
    let mut knots = vec![Point(0, 0); 10];
    let mut tail_history = HashSet::new();
    tail_history.insert(knots[9]);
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
            knots[0] = knots[0] + delta;
            for k in 0..(knots.len() - 1) {
                if !knots[k].touching(knots[k + 1]) {
                    let diff = knots[k] - knots[k + 1];
                    match diff.0.cmp(&0) {
                        Ordering::Less => knots[k + 1].0 -= 1,
                        Ordering::Greater => knots[k + 1].0 += 1,
                        Ordering::Equal => (),
                    }
                    match diff.1.cmp(&0) {
                        Ordering::Less => knots[k + 1].1 -= 1,
                        Ordering::Greater => knots[k + 1].1 += 1,
                        Ordering::Equal => (),
                    }
                }
            }

            // println!("Head: {:?}, Tail: {:?}", head, tail);
            tail_history.insert(knots[9]);
        }
    }

    println!("Answer to part 2: {}", tail_history.len());
}
