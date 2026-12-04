use std::{collections::HashSet, io, vec};

use crate::util::point::Point;

pub fn solve() -> String {
    let mut trees = vec![];
    let mut trees_set = HashSet::new();
    io::stdin().lines().enumerate().for_each(|(row, line)| {
        line.unwrap().chars().enumerate().for_each(|(col, c)| {
            if c == '#' {
                trees.push(Point::new(row as i32, col as i32));
                trees_set.insert(Point::new(row as i32, col as i32));
            }
        })
    });

    let mut total_squares = 0;
    for (i, top_left_tree) in trees.iter().enumerate() {
        let mut curr = i + 1;
        while let Some(top_right_tree) = trees.get(curr)
            && top_left_tree.r == top_right_tree.r
        {
            let square_size = top_right_tree.c - top_left_tree.c;
            let bottom_left = Point::new(top_left_tree.r + square_size, top_left_tree.c);
            let bottom_right = Point::new(top_left_tree.r + square_size, top_right_tree.c);

            if trees_set.contains(&bottom_left) && trees_set.contains(&bottom_right) {
                total_squares += 1;
            }

            curr += 1;
        }
    }

    total_squares.to_string()
}
