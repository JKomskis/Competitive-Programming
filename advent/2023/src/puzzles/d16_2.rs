use std::{cmp::max, collections::VecDeque, io::stdin};

use crate::util::grid::{Grid, Point};

#[derive(Clone, Copy, Debug)]
enum Direction {
    Up = 0,
    Down = 1,
    Left = 2,
    Right = 3,
}

fn get_num_energized(start: (Point, Direction), grid: &Grid<char>) -> i32 {
    let mut visited = vec![vec![[false; 4]; grid.cols() as usize]; grid.rows() as usize];
    visited[start.0.row as usize][start.0.col as usize][start.1 as usize] = true;

    let mut light_beams = VecDeque::from([start]);

    while let Some(beam) = light_beams.pop_front() {
        let mut new_directions = vec![];
        match grid.get(beam.0).unwrap() {
            '/' => match beam.1 {
                Direction::Up => new_directions.push(Direction::Right),
                Direction::Right => new_directions.push(Direction::Up),
                Direction::Down => new_directions.push(Direction::Left),
                Direction::Left => new_directions.push(Direction::Down),
            },
            '\\' => match beam.1 {
                Direction::Up => new_directions.push(Direction::Left),
                Direction::Left => new_directions.push(Direction::Up),
                Direction::Down => new_directions.push(Direction::Right),
                Direction::Right => new_directions.push(Direction::Down),
            },
            '|' => match beam.1 {
                Direction::Left | Direction::Right => {
                    new_directions.push(Direction::Up);
                    new_directions.push(Direction::Down);
                }
                x => new_directions.push(x),
            },
            '-' => match beam.1 {
                Direction::Up | Direction::Down => {
                    new_directions.push(Direction::Left);
                    new_directions.push(Direction::Right);
                }
                x => new_directions.push(x),
            },
            _ => new_directions.push(beam.1),
        }

        for new_dir in new_directions {
            let new_pos = beam.0 + get_delta(new_dir);
            if let Ok(_) = grid.get(new_pos) {
                if !visited[new_pos.row as usize][new_pos.col as usize][new_dir as usize] {
                    visited[new_pos.row as usize][new_pos.col as usize][new_dir as usize] = true;
                    light_beams.push_back((new_pos, new_dir));
                }
            }
        }
    }

    visited
        .iter()
        .map(|row| {
            row.iter()
                .map(|entry| {
                    if entry.iter().any(|visited| *visited) {
                        1
                    } else {
                        0
                    }
                })
                .sum::<i32>()
        })
        .sum::<i32>()
}

fn get_delta(dir: Direction) -> Point {
    match dir {
        Direction::Up => Point::new(-1, 0),
        Direction::Down => Point::new(1, 0),
        Direction::Left => Point::new(0, -1),
        Direction::Right => Point::new(0, 1),
    }
}

pub fn solve() -> String {
    let chars: Vec<Vec<char>> = stdin()
        .lines()
        .map(|line| line.unwrap().chars().collect())
        .collect();

    let grid = Grid::new(chars);

    let mut max_energized = 0;
    for row in 0..grid.rows() {
        max_energized = max(
            max_energized,
            get_num_energized((Point::new(row, 0), Direction::Right), &grid),
        );
        max_energized = max(
            max_energized,
            get_num_energized((Point::new(row, grid.cols() - 1), Direction::Left), &grid),
        );
    }
    for col in 0..grid.cols() {
        max_energized = max(
            max_energized,
            get_num_energized((Point::new(0, col), Direction::Down), &grid),
        );
        max_energized = max(
            max_energized,
            get_num_energized((Point::new(grid.rows() - 1, col), Direction::Up), &grid),
        );
    }

    max_energized.to_string()
}
