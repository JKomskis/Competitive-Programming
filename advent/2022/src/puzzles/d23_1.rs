use std::{io, collections::HashSet, collections::HashMap, cmp::{min, max}};

#[derive(Debug, Clone, Copy, PartialEq, Eq, PartialOrd, Ord, Hash)]
struct Point(i32, i32);

impl Point {
    fn northwest(&self) -> Point {
        Point(self.0 - 1, self.1 - 1)
    }

    fn north(&self) -> Point {
        Point(self.0 - 1, self.1)
    }

    fn northeast(&self) -> Point {
        Point(self.0 - 1, self.1 + 1)
    }

    fn east(&self) -> Point {
        Point(self.0, self.1 + 1)
    }

    fn southeast(&self) -> Point {
        Point(self.0 + 1, self.1 + 1)
    }

    fn south(&self) -> Point {
        Point(self.0 + 1, self.1)
    }

    fn southwest(&self) -> Point {
        Point(self.0 + 1, self.1 - 1)
    }

    fn west(&self) -> Point {
        Point(self.0, self.1 - 1)
    }

    fn neighbors(&self) -> Vec<Point> {
        vec![self.northwest(), self.north(), self.northeast(),
        self.east(), self.southeast(), self.south(),
        self.southwest(), self.west()]
    }

    
}

fn get_bounds(elves: &HashSet<Point>) -> (Point, Point) {
    let (mut min_point, mut max_point) = (Point(i32::MAX, i32::MAX), Point(i32::MIN, i32::MIN));
    for elf in elves {
        min_point.0 = min(min_point.0, elf.0);
        min_point.1 = min(min_point.1, elf.1);

        max_point.0 = max(max_point.0, elf.0);
        max_point.1 = max(max_point.1, elf.1);
    }
    (min_point, max_point)
}

fn _print_map(elves: &HashSet<Point>) {
    let (min_point, max_point) = get_bounds(elves);
    for r in (min_point.0)..(max_point.0+1) {
        for c in (min_point.1)..(max_point.1+1) {
            if !elves.contains(&Point(r, c)) {
                print!(".");
            } else {
                print!("#");
            }
        }
        println!();
    }
    println!();
}

pub fn solve() -> String {
    let mut elves = HashSet::new();
    for (row, line) in io::stdin().lines().map(|x| x.unwrap()).enumerate() {
        for (col, c) in line.chars().enumerate() {
            if c == '#' {
                elves.insert(Point(row as i32, col as i32));
            }
        }
    }

    let mut valid_directions = vec![
        "north".to_string(),
        "south".to_string(),
        "west".to_string(),
        "east".to_string()
    ];

    // _print_map(&elves);

    for _round in 0..10 {
        // Part 1: Propose changes
        let mut proposed_moves = HashMap::new();
        let mut freq_map = HashMap::new();
        for elf in &elves {
            if elf.neighbors().iter().all(|x| !elves.contains(x)) {
                continue;
            }

            for dir in &valid_directions {
                match dir.as_str() {
                    "north" => {
                        if !elves.contains(&elf.northwest())
                            && !elves.contains(&elf.north())
                            && !elves.contains(&elf.northeast()) {
                                proposed_moves.insert(*elf, elf.north());
                                *freq_map.entry(elf.north()).or_insert(0) += 1;
                                break;
                            }
                    },
                    "south" => {
                        if !elves.contains(&elf.southwest())
                            && !elves.contains(&elf.south())
                            && !elves.contains(&elf.southeast()) {
                                proposed_moves.insert(*elf, elf.south());
                                *freq_map.entry(elf.south()).or_insert(0) += 1;
                                break;
                            }
                    },
                    "east" => {
                        if !elves.contains(&elf.northeast())
                            && !elves.contains(&elf.east())
                            && !elves.contains(&elf.southeast()) {
                                proposed_moves.insert(*elf, elf.east());
                                *freq_map.entry(elf.east()).or_insert(0) += 1;
                                break;
                            }
                    },
                    "west" => {
                        if !elves.contains(&elf.northwest())
                            && !elves.contains(&elf.west())
                            && !elves.contains(&elf.southwest()) {
                                proposed_moves.insert(*elf, elf.west());
                                *freq_map.entry(elf.west()).or_insert(0) += 1;
                                break;
                            }
                    },
                    x => panic!("Unexpected direction {}", x)
                }
            }
        }

        // Part 2: Move
        for (old_pos, new_pos) in proposed_moves {
            if *freq_map.get(&new_pos).unwrap_or(&0) > 1 {
                continue;
            } else {
                elves.remove(&old_pos);
                elves.insert(new_pos);
            }
        }

        // println!("After round {}", _round);
        // _print_map(&elves);

        valid_directions.rotate_left(1);
    }

    let mut ans = 0;
    let (min_point, max_point) = get_bounds(&elves);
    for r in (min_point.0)..(max_point.0+1) {
        for c in (min_point.1)..(max_point.1+1) {
            if !elves.contains(&Point(r, c)) {
                ans += 1;
            }
        }
    }

    ans.to_string()
}