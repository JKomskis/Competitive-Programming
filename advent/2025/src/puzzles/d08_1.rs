use std::io;

use crate::util::point3::Point3;
use crate::util::union_find::UnionFind;

pub fn solve() -> String {
    let boxes: Vec<Point3> = io::stdin().lines()
        .map(|line| line.unwrap())
        .map(|line| {
            let mut parts = line.split(',').map(|num| num.parse::<i64>().unwrap());
            Point3::new(parts.next().unwrap(), parts.next().unwrap(), parts.next().unwrap())
        })
        .collect();

    let mut box_pairs = vec![];
    for i in 0..boxes.len() {
        for j in i+1..boxes.len() {
            box_pairs.push(((i, boxes[i]), (j, boxes[j])));
        }
    }
    box_pairs.sort_by(|a, b| {
        a.0.1.euclidian_distance(a.1.1).cmp(&b.0.1.euclidian_distance(b.1.1))
    });

    let boxes_to_merge = 1000;
    let mut circuits = UnionFind::new(boxes.len() as u32);
    for i in 0..boxes_to_merge {
        circuits.union_sets(box_pairs[i].0.0 as u32, box_pairs[i].1.0 as u32);
    }

    let mut circuit_sizes = circuits.get_sizes();
    circuit_sizes.sort_by(|a, b| b.cmp(a));
    (circuit_sizes[0] * circuit_sizes[1] * circuit_sizes[2]).to_string()

}
