use std::io::stdin;

fn quadratic(a: f64, b: f64, c: f64) -> (f64, f64) {
    let sqrt = f64::sqrt(b.powi(2) - 4_f64 * a * c);
    ((-b + sqrt) / (2_f64 * a), (-b - sqrt) / (2_f64 * a))
}

fn approx_equals(a: f64, b: f64) -> bool {
    (a - b).abs() < 0.0000001
}

pub fn solve() -> String {
    let mut time_str = String::new();
    stdin().read_line(&mut time_str).unwrap();
    let time = time_str
        .chars()
        .filter(|c| c.is_digit(10))
        .fold(0_i64, |acc, e| acc * 10 + e.to_digit(10).unwrap() as i64);

    let mut distance_str = String::new();
    stdin().read_line(&mut distance_str).unwrap();
    let distance = distance_str
        .chars()
        .filter(|c| c.is_digit(10))
        .fold(0_i64, |acc, e| acc * 10 + e.to_digit(10).unwrap() as i64);

    println!("Time: {}, Distance: {}", time, distance);
    let roots = quadratic(-1_f64, time as f64, (-1 * distance as i64) as f64);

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

    (upper_bound - lower_bound + 1).to_string()
}
