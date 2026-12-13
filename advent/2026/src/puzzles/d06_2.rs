use std::{
    collections::{HashMap, HashSet, VecDeque},
    io,
    mem::swap,
    // print, println,
    vec,
};

use crate::util::point::Point;

pub fn solve() -> String {
    let mut adj_list = HashMap::new();
    io::stdin().lines().for_each(|line| {
        let line = line.unwrap();
        let mut parts = line.split('-');
        let source = parts.next().unwrap().parse::<i32>().unwrap();
        parts.next().unwrap().split(',').for_each(|n| {
            let dest = n.parse::<i32>().unwrap();
            adj_list
                .entry(source)
                .or_insert(HashSet::new())
                .insert(dest);
            adj_list
                .entry(dest)
                .or_insert(HashSet::new())
                .insert(source);
        });
    });
    // println!("{:?}", adj_list);

    // Create 2D matrix
    // Prime the queue with an arbitrary corner and a first row
    let mut curr = 0;
    let mut queue = VecDeque::new();
    for (src, dests) in adj_list.iter() {
        if dests.len() == 2 {
            curr = *src;
            break;
        }
    }
    loop {
        let neighbors = adj_list.get(&curr).unwrap();
        let prev = curr;
        for n in neighbors {
            if adj_list[n].len() <= 3 && n != queue.back().unwrap_or(&0) {
                curr = *n;
                break;
            }
        }
        queue.push_back(prev);
        // Stop at the next corner
        if adj_list[&curr].len() == 2 {
            break;
        }
    }
    queue.push_back(curr);
    // println!("{:?}", queue);

    // Convert to matrix
    let matrix_size = (adj_list.len() as f64).sqrt() as usize;
    let mut matrix = vec![vec![0; matrix_size]; matrix_size];
    let mut matrix_locations = HashMap::new();
    let mut curr_idx = 0;
    while let Some(curr) = queue.pop_front() {
        matrix[curr_idx / matrix_size][curr_idx % matrix_size] = curr;
        matrix_locations.insert(
            curr,
            Point::new(
                (curr_idx / matrix_size) as i32,
                (curr_idx % matrix_size) as i32,
            ),
        );
        let neighbors = adj_list.remove(&curr).unwrap();
        for n in neighbors {
            adj_list.get_mut(&n).unwrap().remove(&curr);
            if n != *queue.front().unwrap() {
                queue.push_back(n);
            }
        }
        curr_idx += 1;
    }
    // for row in matrix.iter() {
    //     for val in row.iter() {
    //         print!("{} ", val);
    //     }
    //     println!();
    // }

    let mut point1_to2_offset =
        *matrix_locations.get(&2).unwrap() - *matrix_locations.get(&1).unwrap();
    // let point1_location = Point::new(11, 20);
    // let point2_location = Point::new(10, 22);
    // let target_point_id = 7;
    let point1_location = Point::new(47, 30);
    let point2_location = Point::new(29, 59);
    let target_point_id = 2026;
    let expected_offset = point2_location - point1_location;

    let flip = point1_to2_offset.r.abs() != expected_offset.r.abs();
    if flip {
        swap(&mut point1_to2_offset.r, &mut point1_to2_offset.c);
    }
    let mut multiplier = Point::new(1, 1);
    if (point1_to2_offset.r > 0 && expected_offset.r < 0)
        || (point1_to2_offset.r < 0 && expected_offset.r > 0)
    {
        multiplier.r = -1;
    }
    if (point1_to2_offset.c > 0 && expected_offset.c < 0)
        || (point1_to2_offset.c < 0 && expected_offset.c > 0)
    {
        multiplier.c = -1;
    }

    let target_point_to1_offset =
        *matrix_locations.get(&target_point_id).unwrap() - *matrix_locations.get(&1).unwrap();
    let mut real_target_point = target_point_to1_offset;
    if flip {
        swap(&mut real_target_point.r, &mut real_target_point.c);
    }
    real_target_point = real_target_point * multiplier + point1_location;
    // println!("point1_to2_offset {:?}", point1_to2_offset);
    // println!("expected_offset {:?}", expected_offset);
    // println!("multiplier {:?}, flip {}", multiplier, flip);
    // println!("taget_point_to1_offset {:?}", target_point_to1_offset);
    // println!("real_target_point {:?}", real_target_point);

    format!("{},{}", real_target_point.r, real_target_point.c)
}
