use std::{io, collections::{HashSet, VecDeque}, cmp::Ordering, ops};

#[derive(Debug, Clone, Copy, PartialEq, Eq, PartialOrd, Ord, Hash)]
struct Point(i32, i32);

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

#[derive(Debug, PartialEq, Eq, PartialOrd, Ord, Hash)]
struct Blizzard {
    start_pos: Point,
    direction: Point
}

#[derive(Debug, Clone, Copy, PartialEq, Eq, Hash)]
struct State {
    pos: Point,
    time: u32
}

impl Ord for State {
    fn cmp(&self, other: &Self) -> Ordering {
        // self.pos.cmp(&other.pos)
        //     .then_with(|| other.time.cmp(&self.time))
        other.time.cmp(&self.time)
            .then_with(|| self.pos.cmp(&other.pos))
    }
}

impl PartialOrd for State {
    fn partial_cmp(&self, other: &Self) -> Option<Ordering> {
        Some(self.cmp(other))
    }
}

fn blizzard_at_time(b: &HashSet<Blizzard>, state: State, rows: i32, cols: i32) -> bool {
    let t = state.time % lcm(rows-2, cols-2) as u32;
    for dir in [Point(-1, 0), Point(1, 0), Point(0, -1), Point(0, 1)] {
        let mut final_pos = state.pos;
        for _ in 0..t {
            final_pos = final_pos - dir;
            if final_pos.0 == rows-1 {
                final_pos.0 = 1;
            }
            if final_pos.0 == 0 {
                final_pos.0 = rows-2;
            }
            if final_pos.1 == cols-1 {
                final_pos.1 = 1;
            }
            if final_pos.1 == 0 {
                final_pos.1 = cols-2;
            }
        }
        if b.contains(&Blizzard{start_pos: final_pos, direction: dir}) {
            return true;
        }
    }

    false
    
}

fn gcd(m: i32, n: i32) -> i32 {
    if m < n {
        gcd(n, m)
    } else if (m % n) == 0 {
        n
    } else {
        gcd(n, m % n)
    }
}

fn lcm(m: i32, n: i32) -> i32 {
    m * n / gcd(m, n)
}

fn shortest_time(blizzards: &HashSet<Blizzard>, rows: i32, cols: i32, start: Point, end: Point, start_time: u32) -> u32 {
    let neighbors = vec![Point(1, 0), Point(-1, 0), Point(0, 1), Point(0, -1), Point(0, 0)];
    let mut visited = HashSet::new();
    let mut queue = VecDeque::new();
    queue.push_back(State{pos: start, time: start_time});
    while let Some(state) = queue.pop_front() {
        if state.pos == end {
            return state.time
        }

        // println!("{:?}", state);

        for n in &neighbors {
            let new_point = state.pos + *n;
            if new_point == end {
                queue.push_back(State{pos: new_point, time: state.time + 1});
            }

            let new_state = State{pos: new_point, time: state.time + 1};
            let cycle_state_time = (state.time + 1) % lcm(rows-2, cols-2) as u32;
            let new_state_visited = State{pos: new_point, time: cycle_state_time};
            if new_point == start && !visited.contains(&new_state_visited) {
                queue.push_back(new_state);
                visited.insert(new_state_visited);
            }
            if new_point.0 >= 1 && new_point.0 < rows-1
                && new_point.1 >= 1 && new_point.1 < cols-1
                && !blizzard_at_time(blizzards, new_state, rows, cols)
                && !visited.contains(&new_state_visited) {
                    queue.push_back(new_state);
                    visited.insert(new_state_visited);
                }
        }
    }

    panic!("Goal not found")
}


pub fn solve() -> String {
    let mut blizzards = HashSet::new();
    let (mut rows, mut cols) = (0, 0);
    for (row, line) in io::stdin().lines().map(|x| x.unwrap()).enumerate() {
        for (col, c) in line.chars().enumerate() {
            match c {
                '>' => {blizzards.insert(Blizzard{ start_pos: Point(row as i32, col as i32), direction: Point(0, 1)});},
                '<' => {blizzards.insert(Blizzard{ start_pos: Point(row as i32, col as i32), direction: Point(0, -1)});},
                'v' => {blizzards.insert(Blizzard{ start_pos: Point(row as i32, col as i32), direction: Point(1, 0)});},
                '^' => {blizzards.insert(Blizzard{ start_pos: Point(row as i32, col as i32), direction: Point(-1, 0)});},
                _ => ()
            }
        }
        rows += 1;
        cols = (line.len()) as i32;
    }
    let start = Point(0 ,1);
    let finish = Point(rows-1, cols-2);

    let time1 = shortest_time(&blizzards, rows, cols, start, finish, 0);
    let time2 = shortest_time(&blizzards, rows, cols, finish, start, time1);
    let time3 = shortest_time(&blizzards, rows, cols, start, finish, time2);
    println!("{} {} {}", time1, time2, time3);
    time3.to_string()
}