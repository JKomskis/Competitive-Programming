use std::{
    collections::{BinaryHeap, HashSet},
    io::stdin,
};

use crate::util::grid::{Grid, Point};

#[derive(Clone, Copy, PartialEq, Eq, Hash)]
enum Direction {
    Up,
    Down,
    Left,
    Right,
}

fn turn_left(dir: Direction) -> Direction {
    match dir {
        Direction::Up => Direction::Left,
        Direction::Left => Direction::Down,
        Direction::Down => Direction::Right,
        Direction::Right => Direction::Up,
    }
}

fn turn_right(dir: Direction) -> Direction {
    match dir {
        Direction::Up => Direction::Right,
        Direction::Right => Direction::Down,
        Direction::Down => Direction::Left,
        Direction::Left => Direction::Up,
    }
}

fn get_direction_delta(dir: Direction) -> Point {
    match dir {
        Direction::Up => Point::new(-1, 0),
        Direction::Down => Point::new(1, 0),
        Direction::Left => Point::new(0, -1),
        Direction::Right => Point::new(0, 1),
    }
}

#[derive(Clone, Copy, PartialEq, Eq, Hash)]
struct LocationInfo {
    pos: Point,
    direction: Direction,
    num_straight: u32,
}

#[derive(Clone, Copy, PartialEq, Eq)]
struct State {
    heat_loss: u32,
    loc: LocationInfo,
}

impl PartialOrd for State {
    fn partial_cmp(&self, other: &Self) -> Option<std::cmp::Ordering> {
        other.heat_loss.partial_cmp(&self.heat_loss)
    }
}

impl Ord for State {
    fn cmp(&self, other: &Self) -> std::cmp::Ordering {
        other.heat_loss.cmp(&self.heat_loss)
    }
}

pub fn solve() -> String {
    let chars: Vec<Vec<u32>> = stdin()
        .lines()
        .map(|line| {
            line.unwrap()
                .chars()
                .map(|c| c.to_digit(10).unwrap())
                .collect()
        })
        .collect();

    let grid = Grid::new(chars);

    let mut heap = BinaryHeap::new();
    heap.push(State {
        heat_loss: *grid.get(Point::new(0, 1)).unwrap(),
        loc: LocationInfo {
            pos: Point::new(0, 1),
            direction: Direction::Right,
            num_straight: 1,
        },
    });
    heap.push(State {
        heat_loss: *grid.get(Point::new(1, 0)).unwrap(),
        loc: LocationInfo {
            pos: Point::new(1, 0),
            direction: Direction::Down,
            num_straight: 1,
        },
    });
    let mut visited = HashSet::new();

    while !heap.is_empty() {
        let state = heap.pop().unwrap();

        if state.loc.pos == Point::new(grid.rows() - 1, grid.cols() - 1) {
            return state.heat_loss.to_string();
        }

        if visited.contains(&state.loc) {
            continue;
        }
        visited.insert(state.loc);

        if state.loc.num_straight >= 4 {
            let left_new_direction = turn_left(state.loc.direction);
            let left_new_point = state.loc.pos + get_direction_delta(left_new_direction);
            if let Ok(add_heat_loss) = grid.get(left_new_point) {
                let turn_left = State {
                    heat_loss: state.heat_loss + add_heat_loss,
                    loc: LocationInfo {
                        pos: left_new_point,
                        direction: left_new_direction,
                        num_straight: 1,
                    },
                };
                if !visited.contains(&turn_left.loc) {
                    heap.push(turn_left);
                }
            }

            let right_new_direction = turn_right(state.loc.direction);
            let right_new_point = state.loc.pos + get_direction_delta(right_new_direction);
            if let Ok(add_heat_loss) = grid.get(right_new_point) {
                let turn_right = State {
                    heat_loss: state.heat_loss + add_heat_loss,
                    loc: LocationInfo {
                        pos: right_new_point,
                        direction: right_new_direction,
                        num_straight: 1,
                    },
                };
                if !visited.contains(&turn_right.loc) {
                    heap.push(turn_right);
                }
            }
        }

        if state.loc.num_straight < 10 {
            let straight_new_point = state.loc.pos + get_direction_delta(state.loc.direction);
            if let Ok(add_heat_loss) = grid.get(straight_new_point) {
                let straight = State {
                    heat_loss: state.heat_loss + add_heat_loss,
                    loc: LocationInfo {
                        pos: straight_new_point,
                        direction: state.loc.direction,
                        num_straight: state.loc.num_straight + 1,
                    },
                };
                if !visited.contains(&straight.loc) {
                    heap.push(straight);
                }
            }
        }
    }

    panic!("Path to destination not found")
}
