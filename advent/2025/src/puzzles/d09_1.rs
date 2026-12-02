use std::{cmp, io};

use crate::util::point3::Point3;

pub fn solve() -> String {
    let mut points = vec![];
    for line in io::stdin().lines().map(|line| line.unwrap()) {
        let mut parts = line.split(',').map(|n| n.parse::<i64>().unwrap());
        points.push(Point3{x: parts.next().unwrap(), y: parts.next().unwrap(), z: 0});
    }

    let mut ans = 0;
    for i in 0..points.len() {
        for j in i+1..points.len() {
            let area = (points[i].x.abs_diff(points[j].x) + 1) * (points[i].y.abs_diff(points[j].y) + 1);
            ans = cmp::max(ans, area);
        }
    }
    ans.to_string()
}