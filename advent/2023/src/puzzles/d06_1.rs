use std::{io::stdin, iter::zip};

fn quadratic(a: f64, b: f64, c: f64) -> (f64, f64) {
    let sqrt = f64::sqrt(b.powi(2) - 4_f64 * a * c);
    ((-b + sqrt) / (2_f64 * a), (-b - sqrt) / (2_f64 * a))
}

fn approx_equals(a: f64, b: f64) -> bool {
    (a - b).abs() < 0.0000001
}

pub fn solve() -> String {
    let mut ans = 1;

    let mut times_str = String::new();
    stdin().read_line(&mut times_str).unwrap();
    let times = times_str
        .split_ascii_whitespace()
        .skip(1)
        .map(|time| time.parse::<u32>().unwrap());

    let mut distances_str = String::new();
    stdin().read_line(&mut distances_str).unwrap();
    let distances = distances_str
        .split_ascii_whitespace()
        .skip(1)
        .map(|distance| distance.parse::<u32>().unwrap());

    for (time, distance) in zip(times, distances) {
        println!("Time: {}, Distance: {}", time, distance);
        let roots = quadratic(-1_f64, time as f64, (-1 * distance as i32) as f64);

        println!("Roots: ({}, {})", roots.0, roots.1);

        let lower_bound = if approx_equals(roots.0, roots.0.floor()) {
            roots.0.floor() as i64 + 1
        } else {
            roots.0.ceil() as i64
        };

        let upper_bound = if approx_equals(roots.1, roots.1.ceil()) {
            roots.1.ceil() as i64 - 1
        } else {
            roots.1.floor() as i64
        };

        println!(
            "Lower bound: {}, Upper bound: {}, Ways: {}",
            lower_bound,
            upper_bound,
            upper_bound - lower_bound + 1
        );

        ans *= upper_bound - lower_bound + 1;
    }

    ans.to_string()
}
