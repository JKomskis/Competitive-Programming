use std::{
    cmp::max,
    collections::{HashMap, HashSet},
    io, ops,
};

#[derive(Debug, Clone, Copy, PartialEq, Eq, PartialOrd, Ord, Hash)]
struct Point(i64, i64);

impl ops::Add<Point> for Point {
    type Output = Point;

    fn add(self, rhs: Point) -> Self::Output {
        Point(self.0 + rhs.0, self.1 + rhs.1)
    }
}

struct Rock {
    spaces: Vec<Point>,
}

impl Rock {
    fn collides(&self, rocks: &HashSet<Point>, base_pos: Point) -> bool {
        self.spaces.iter().any(|x| {
            let abs_pos = *x + base_pos;
            rocks.contains(&abs_pos) || abs_pos.0 < 0 || abs_pos.0 >= 7
        })
    }
}

fn _draw(rock: &HashSet<Point>, highest_y: i64) {
    for y in ((highest_y - 10)..(highest_y + 1)).rev() {
        for x in 0..7 {
            if rock.contains(&Point(x, y)) {
                print!("#");
            } else {
                print!(" ");
            }
        }
        println!();
    }
}

fn get_top_rows(rock: &HashSet<Point>, highest_y: i64) -> String {
    let mut res = String::new();
    for y in ((highest_y - 100)..(highest_y + 1)).rev() {
        for x in 0..7 {
            if rock.contains(&Point(x, y)) {
                res.push('#');
            } else {
                res.push(' ');
            }
        }
        res.push('\n');
    }
    res
}

pub fn solve() -> String {
    let jet_pattern = io::stdin().lines().next().unwrap().unwrap();
    let rocks = vec![
        Rock {
            spaces: vec![Point(0, 0), Point(1, 0), Point(2, 0), Point(3, 0)],
        },
        Rock {
            spaces: vec![
                Point(0, 1),
                Point(1, 0),
                Point(1, 1),
                Point(1, 2),
                Point(2, 1),
            ],
        },
        Rock {
            spaces: vec![
                Point(0, 0),
                Point(1, 0),
                Point(2, 0),
                Point(2, 1),
                Point(2, 2),
            ],
        },
        Rock {
            spaces: vec![Point(0, 0), Point(0, 1), Point(0, 2), Point(0, 3)],
        },
        Rock {
            spaces: vec![Point(0, 0), Point(0, 1), Point(1, 0), Point(1, 1)],
        },
    ];

    let mut rock = HashSet::new();
    for i in 0..8 {
        rock.insert(Point(i, 0));
    }
    let mut highest_y = 0;
    let mut jet_idx = 0;

    let mut history = HashMap::new();
    let mut i = 0;
    while i < 1000000000000i64 {
        let curr_rock = &rocks[(i % rocks.len() as i64) as usize];
        let mut curr = Point(2, highest_y + 4);

        loop {
            let next_pos = match jet_pattern.as_bytes()[jet_idx] as char {
                '<' => curr + Point(-1, 0),
                '>' => curr + Point(1, 0),
                c => panic!("Unexpected char {}", c),
            };
            jet_idx = (jet_idx + 1) % jet_pattern.len();
            if !curr_rock.collides(&rock, next_pos) {
                curr = next_pos;
            }

            let next_pos = curr + Point(0, -1);
            if !curr_rock.collides(&rock, next_pos) {
                curr = next_pos;
            } else {
                for space in &curr_rock.spaces {
                    let abs_space = curr + *space;
                    rock.insert(abs_space);
                    highest_y = max(highest_y, abs_space.1);
                }

                if i > 100 {
                    let top = get_top_rows(&rock, highest_y);
                    if let Some((past_round, old_highest_y)) = history.get(&top) {
                        // println!(
                        //     "Round {}: y={}, round {}: y={}",
                        //     i, highest_y, past_round, old_highest_y
                        // );
                        let rounds_left = 1000000000000 - i - 1;
                        let period = i - past_round;
                        let y_diff = highest_y - old_highest_y;
                        if rounds_left % period == 0 {
                            let iters = rounds_left / period;
                            return (highest_y + y_diff * iters).to_string();
                        }
                    }
                    history.insert(top, (i, highest_y));
                }

                break;
            }
        }
        i += 1;
    }

    panic!("No period found!");
}
