use crate::util::grid::{Grid, Point};
use std::{collections::HashSet, io::stdin};

fn has_north_connection(c: char) -> bool {
    c == 'S' || c == '|' || c == 'J' || c == 'L'
}

fn has_south_connection(c: char) -> bool {
    c == 'S' || c == '|' || c == '7' || c == 'F'
}

fn has_east_connection(c: char) -> bool {
    c == 'S' || c == '-' || c == 'L' || c == 'F'
}

fn has_west_connection(c: char) -> bool {
    c == 'S' || c == '-' || c == '7' || c == 'J'
}

fn are_connected(a: char, a_point: Point, b: char, b_point: Point) -> bool {
    let delta = b_point - a_point;
    match delta {
        Point { row: -1, col: 0 } => has_north_connection(a) && has_south_connection(b),
        Point { row: 0, col: -1 } => has_west_connection(a) && has_east_connection(b),
        Point { row: 0, col: 1 } => has_east_connection(a) && has_west_connection(b),
        Point { row: 1, col: 0 } => has_south_connection(a) && has_north_connection(b),
        x => panic!("Illegal delta point {:?}", x),
    }
}

pub fn solve() -> String {
    let chars: Vec<Vec<char>> = stdin()
        .lines()
        .map(|line| line.unwrap().chars().collect())
        .collect();
    let grid = Grid::new(chars);
    // let mut flood_fill = Grid::new_empty(grid.rows(), grid.cols(), '.');
    let mut loop_points = HashSet::new();
    let mut vertices = vec![];

    let mut starting_point = Point::new(0, 0);
    for r in 0..grid.rows() {
        for c in 0..grid.cols() {
            let point = Point::new(r, c);
            if *grid.get(point).unwrap() == 'S' {
                starting_point = point;
            }
        }
    }

    let neighbors = vec![
        Point::new(-1, 0),
        Point::new(0, -1),
        Point::new(0, 1),
        Point::new(1, 0),
    ];

    let mut previous_point = starting_point;
    let mut curr_point = starting_point;
    loop_points.insert(starting_point);
    loop {
        for delta_point in &neighbors {
            let probe_point = curr_point + *delta_point;
            let probe_point_value = grid.get(probe_point);

            if probe_point_value.is_ok()
                && are_connected(
                    *grid.get(curr_point).unwrap(),
                    curr_point,
                    *probe_point_value.unwrap(),
                    probe_point,
                )
                && probe_point != previous_point
            {
                previous_point = curr_point;
                curr_point = probe_point;
                loop_points.insert(curr_point);
                if *grid.get(curr_point).unwrap() != '|' && *grid.get(curr_point).unwrap() != '-' {
                    vertices.push(curr_point);
                }
                break;
            }
        }

        if curr_point == starting_point {
            break;
        }
    }

    // println!("Vertices: {:?}", vertices);

    let mut area = 0_i64;
    for i in 0..vertices.len() {
        let j = (i + 1) % vertices.len();
        area +=
            (vertices[i].col * vertices[j].row) as i64 - (vertices[j].col * vertices[i].row) as i64;
    }
    area = area.abs() / 2;

    println!("Area: {}, Boundary Points: {}", area, loop_points.len());

    let interior_points = area - loop_points.len() as i64 / 2 + 1;

    // println!("{}", flood_fill);

    interior_points.to_string()
}
