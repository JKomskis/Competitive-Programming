use std::{collections::VecDeque, io};

use crate::util::{grid::Grid, point::Point, unionfind::UnionFind};

fn base_cost(c: char) -> i64 {
    match c {
        '|' => 2,
        '-' => 3,
        'F' => 5,
        '7' => 7,
        'L' => 11,
        'J' => 13,
        _ => 0,
    }
}

fn wire_neighbors(p: Point, c: char) -> Vec<Point> {
    match c {
        '|' => vec![p + Point::new(-1, 0), p + Point::new(1, 0)],
        '-' => vec![p + Point::new(0, -1), p + Point::new(0, 1)],
        'F' => vec![p + Point::new(1, 0), p + Point::new(0, 1)],
        '7' => vec![p + Point::new(1, 0), p + Point::new(0, -1)],
        'L' => vec![p + Point::new(-1, 0), p + Point::new(0, 1)],
        'J' => vec![p + Point::new(-1, 0), p + Point::new(0, -1)],
        _ => vec![],
    }
}

fn connects_down(c: char) -> bool {
    match c {
        '|' => true,
        'F' => true,
        '7' => true,
        _ => false,
    }
}

fn connects_up(c: char) -> bool {
    match c {
        '|' => true,
        'L' => true,
        'J' => true,
        _ => false,
    }
}

fn connects_right(c: char) -> bool {
    match c {
        '-' => true,
        'F' => true,
        'L' => true,
        _ => false,
    }
}

fn connects_left(c: char) -> bool {
    match c {
        '-' => true,
        '7' => true,
        'J' => true,
        _ => false,
    }
}

fn wire_from_offsets(a: Point, b: Point) -> char {
    match (a, b) {
        (Point { r: -1, c: 0 }, Point { r: 0, c: -1 }) => 'J',
        (Point { r: -1, c: 0 }, Point { r: 0, c: 1 }) => 'L',
        (Point { r: -1, c: 0 }, Point { r: 1, c: 0 }) => '|',
        (Point { r: 1, c: 0 }, Point { r: 0, c: -1 }) => '7',
        (Point { r: 1, c: 0 }, Point { r: 0, c: 1 }) => 'F',
        (Point { r: 1, c: 0 }, Point { r: -1, c: 0 }) => '|',
        (Point { r: 0, c: -1 }, Point { r: 0, c: 1 }) => '-',
        (Point { r: 0, c: -1 }, Point { r: -1, c: 0 }) => 'J',
        (Point { r: 0, c: -1 }, Point { r: 1, c: 0 }) => '7',
        (Point { r: 0, c: 1 }, Point { r: 0, c: -1 }) => '-',
        (Point { r: 0, c: 1 }, Point { r: -1, c: 0 }) => 'L',
        (Point { r: 0, c: 1 }, Point { r: 1, c: 0 }) => 'F',
        (a, b) => panic!("Unexpected state: {:?} {:?}", a, b),
    }
}

fn wire_to_offsets(c: char) -> (Point, Point) {
    match c {
        '|' => (Point { r: 1, c: 0 }, Point { r: -1, c: 0 }),
        '-' => (Point { r: 0, c: -1 }, Point { r: 0, c: 1 }),
        'F' => (Point { r: 1, c: 0 }, Point { r: 0, c: 1 }),
        '7' => (Point { r: 1, c: 0 }, Point { r: 0, c: -1 }),
        'L' => (Point { r: -1, c: 0 }, Point { r: 0, c: 1 }),
        'J' => (Point { r: -1, c: 0 }, Point { r: 0, c: -1 }),
        x => panic!("Unexpected state: {}", x),
    }
}

fn deduce(neighbors: &Vec<(Point, &char)>) -> Option<char> {
    let must_connect_to = neighbors
        .iter()
        .filter(|&&(point, neighbor_c)| {
            (point == Point::new(-1, 0)
                && (*neighbor_c == 'F' || *neighbor_c == '7' || *neighbor_c == '|'))
                || (point == Point::new(1, 0)
                    && (*neighbor_c == 'L' || *neighbor_c == 'J' || *neighbor_c == '|'))
                || (point == Point::new(0, -1)
                    && (*neighbor_c == 'F' || *neighbor_c == 'L' || *neighbor_c == '-'))
                || (point == Point::new(0, 1)
                    && (*neighbor_c == '7' || *neighbor_c == 'J' || *neighbor_c == '-'))
        })
        .collect::<Vec<&(Point, &char)>>();

    let may_connect_to = neighbors
        .iter()
        .filter(|&&(_, neighbor_c)| *neighbor_c == '.')
        .collect::<Vec<&(Point, &char)>>();

    assert!(
        must_connect_to.len() <= 2,
        "must_connect_to: {:?}",
        must_connect_to
    );

    if must_connect_to.len() == 2
        || (must_connect_to.len() == 1 && may_connect_to.len() == 1)
        || (must_connect_to.len() == 0 && may_connect_to.len() == 2)
    {
        let (a, b) = if must_connect_to.len() == 2 {
            (must_connect_to[0].0, must_connect_to[1].0)
        } else if must_connect_to.len() == 1 {
            (must_connect_to[0].0, may_connect_to[0].0)
        } else {
            (may_connect_to[0].0, may_connect_to[1].0)
        };

        return Some(wire_from_offsets(a, b));
    } else {
        None
    }
}

fn get_legal_dot_neighbors(grid: &Grid<char>, components: &mut UnionFind, p: Point) -> Vec<Point> {
    grid.cardinal_neighbors(p, true)
        .into_iter()
        .filter(|&(neighbor_p, c)| {
            (*c == '.')
                && (components.find(grid.get_rank(p)) != components.find(grid.get_rank(neighbor_p)))
        })
        .map(|(neighbor_p, _)| neighbor_p)
        .collect()
}

fn deduce_and_iterate(
    grid: &mut Grid<char>,
    components: &mut UnionFind,
    start_point: Point,
) -> Vec<Point> {
    let mut to_recheck = Vec::new();
    let mut queue = VecDeque::new();
    for (neighbor_p, _) in grid.cardinal_neighbors(start_point, true) {
        queue.push_back(neighbor_p);
    }

    while let Some(p) = queue.pop_front() {
        if *grid.get(p).unwrap() != '.' {
            continue;
        }

        if let Some(new_value) = deduce(&grid.cardinal_neighbors(p, false)) {
            *grid.get_mut(p).unwrap() = new_value;
            let (a, b) = wire_to_offsets(new_value);

            components.union(grid.get_rank(p), grid.get_rank(p + a));
            components.union(grid.get_rank(p), grid.get_rank(p + b));

            for (neighbor_p, _) in grid.cardinal_neighbors(p, true) {
                queue.push_back(neighbor_p);
            }
        } else {
            to_recheck.push(p);
        }
    }
    to_recheck
}

pub fn solve() -> String {
    let input = io::stdin()
        .lines()
        .map(|line| line.unwrap().trim().chars().collect())
        .collect::<Vec<Vec<char>>>();
    let mut grid = Grid::new(input);

    // Initial pass: deduce and add points to re-check to queue
    let mut queue = VecDeque::new();
    for r in 0..grid.rows() {
        for c in 0..grid.cols() {
            if *grid.get(Point::new(r, c)).unwrap() != '.' {
                continue;
            }

            let neighbors = grid.cardinal_neighbors(Point { r, c }, false);
            if let Some(x) = deduce(&neighbors) {
                // println!("{},{} = {}", r, c, x);
                *grid.get_mut(Point { r, c }).unwrap() = x;

                for previous_neighbor_offset in [Point::new(-1, 0), Point::new(0, -1)] {
                    let previous_neighbor = Point::new(
                        r + previous_neighbor_offset.r,
                        c + previous_neighbor_offset.c,
                    );
                    if let Ok('.') = grid.get(previous_neighbor) {
                        queue.push_back(previous_neighbor);
                    }
                }
            }
        }
    }

    // Process queue and add neighbors as needed
    while let Some(point) = queue.pop_front() {
        let neighbors = grid.cardinal_neighbors(point, false);
        if let Some(x) = deduce(&neighbors) {
            *grid.get_mut(point).unwrap() = x;

            for neighbor_offset in [(-1, 0), (1, 0), (0, -1), (0, 1)] {
                let neighbor = Point::new(point.r + neighbor_offset.0, point.c + neighbor_offset.1);
                if let Ok('.') = grid.get(neighbor) {
                    queue.push_back(neighbor);
                }
            }
        }
    }

    // Union find connected components
    // Include '.' next to a wire as part of the component
    let mut components = UnionFind::new(grid.rows() * grid.cols());
    for r in 0..grid.rows() {
        for c in 0..grid.cols() {
            let curr_point = Point::new(r, c);
            for neighbor in wire_neighbors(curr_point, *grid.get(curr_point).unwrap()) {
                components.union(grid.get_rank(curr_point), grid.get_rank(neighbor));
            }
        }
    }
    // println!("Components: {}", components.num_components());

    // Determine remaining . by ruling out choices that would create loops
    for r in 0..grid.rows() {
        for c in 0..grid.cols() {
            let curr_point = Point::new(r, c);
            if *grid.get(curr_point).unwrap() != '.' {
                continue;
            }

            queue.push_back(curr_point);
        }
    }

    // println!("{}", grid);

    while let Some(p) = queue.pop_front() {
        if *grid.get(p).unwrap() != '.' {
            continue;
        }
        // println!("Checking {:?}", p);
        let must_connect_to = if let Ok(x) = grid.get(p + Point::new(-1, 0))
            && connects_down(*x)
        {
            p + Point::new(-1, 0)
        } else if let Ok(x) = grid.get(p + Point::new(1, 0))
            && connects_up(*x)
        {
            p + Point::new(1, 0)
        } else if let Ok(x) = grid.get(p + Point::new(0, 1))
            && connects_left(*x)
        {
            p + Point::new(0, 1)
        } else if let Ok(x) = grid.get(p + Point::new(0, -1))
            && connects_right(*x)
        {
            p + Point::new(0, -1)
        } else {
            queue.push_back(p);
            continue;
        };

        let possible_neighbors = get_legal_dot_neighbors(&grid, &mut components, p);
        if possible_neighbors.len() == 1 {
            // println!(
            //     "Must connect to: {:?}, possible_neighbors: {:?}",
            //     must_connect_to, possible_neighbors
            // );
            *grid.get_mut(p).unwrap() =
                wire_from_offsets(must_connect_to - p, possible_neighbors[0] - p);

            components.union(grid.get_rank(p), grid.get_rank(possible_neighbors[0]));

            let to_recheck = deduce_and_iterate(&mut grid, &mut components, p);

            for neighbor in to_recheck {
                queue.push_back(neighbor);
            }
        } else {
            queue.push_back(p);
        }

        // println!("{}", grid);
    }

    // println!("{}", grid);

    // Calculate cost to print
    let mut total_cost = 0_i64;
    for r in 0..grid.rows() {
        for c in 0..grid.cols() {
            total_cost += base_cost(*grid.get(Point { r, c }).unwrap()) * (1 + r + c * 1000) as i64;
        }
    }
    total_cost.to_string()
}
