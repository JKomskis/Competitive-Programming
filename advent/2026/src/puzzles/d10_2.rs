use std::{
    collections::{BinaryHeap, HashSet, VecDeque},
    io,
};

use crate::util::{grid::Grid, point::Point};

#[derive(Debug, PartialEq, Eq)]
struct State {
    priority: i32,
    curr_steps: i32,
    state: Vec<Point>,
}

impl Ord for State {
    fn cmp(&self, other: &Self) -> std::cmp::Ordering {
        (other.priority + other.curr_steps).cmp(&(&self.priority + &self.curr_steps))
    }
}

impl PartialOrd for State {
    fn partial_cmp(&self, other: &Self) -> Option<std::cmp::Ordering> {
        Some(self.cmp(other))
    }
}

fn get_priority(shelter_distance: &Grid<i32>, robots: &Vec<Point>) -> i32 {
    // robots
    //     .iter()
    //     .fold(0, |acc, r| acc + *shelter_distance.get(*r).unwrap())
    robots
        .iter()
        .fold(0, |acc, r| acc.max(*shelter_distance.get(*r).unwrap()))
}

fn get_fewest_instructions_to_shelters(region: Grid<char>) -> i64 {
    let mut robots = vec![];
    let mut shelters = vec![];
    for r in 0..region.rows() {
        for c in 0..region.cols() {
            let p = Point::new(r, c);
            if *region.get(p).unwrap() == '@' {
                robots.push(p);
            }
            if *region.get(p).unwrap() == 'S' {
                shelters.push(p);
            }
        }
    }

    // For each shelter, BFS and record how many steps each point is from it
    let mut shelter_distance = Grid::new_empty(region.rows(), region.cols(), 0);
    for shelter in shelters {
        let mut queue = VecDeque::from([(shelter, 0)]);
        let mut visited = HashSet::new();

        while let Some((curr_point, curr_steps)) = queue.pop_front() {
            if visited.contains(&curr_point) {
                continue;
            }

            *shelter_distance.get_mut(curr_point).unwrap() = curr_steps;

            visited.insert(curr_point);

            for (neighbor_p, neighbor_val) in region.cardinal_neighbors(curr_point, true) {
                if visited.contains(&neighbor_p) {
                    continue;
                }

                if *neighbor_val != '#' {
                    queue.push_back((neighbor_p, curr_steps + 1));
                }
            }
        }
    }

    // A* search shortest path to the nearest shelter
    // Prioritize those with the smallest curr_steps + max(shelter_distance)
    let mut queue = BinaryHeap::from([State {
        priority: get_priority(&shelter_distance, &robots),
        curr_steps: 0,
        state: robots,
    }]);
    let mut visited = HashSet::new();

    while let Some(State {
        priority: _,
        curr_steps,
        state: curr_state,
    }) = queue.pop()
    {
        if visited.contains(&curr_state) {
            continue;
        }
        // println!("{:?}, {}", curr_state, curr_steps);

        if curr_state.iter().all(|r| *region.get(*r).unwrap() == 'S') {
            // println!("{}", curr_steps);
            return curr_steps as i64;
        }

        visited.insert(curr_state.clone());

        for delta in [Point::DOWN, Point::UP, Point::LEFT, Point::RIGHT] {
            let new_state = curr_state
                .iter()
                .map(|p| {
                    let new_point = *p + delta;
                    if let Ok(val) = region.get(new_point)
                        && *val != '#'
                    {
                        new_point
                    } else {
                        *p
                    }
                })
                .collect::<Vec<Point>>();
            if visited.contains(&new_state) {
                continue;
            }

            queue.push(State {
                priority: get_priority(&shelter_distance, &new_state),
                curr_steps: curr_steps + 1,
                state: new_state,
            });
        }
    }
    panic!("Path not found")
}

pub fn solve() -> String {
    let mut ans = 1_i64;
    let mut region_chars: Vec<Vec<char>> = vec![];
    for line in io::stdin().lines().map(|l| l.unwrap()) {
        if line.trim().is_empty() {
            let grid = Grid::new(region_chars);
            // println!("{}", grid);
            ans *= get_fewest_instructions_to_shelters(grid);
            region_chars = vec![];
        } else {
            region_chars.push(line.trim().chars().collect());
        }
    }

    let grid = Grid::new(region_chars);
    // println!("{}", grid);
    ans *= get_fewest_instructions_to_shelters(grid);

    ans.to_string()
}
