use clap::Parser;
use std::time::Instant;
mod puzzles;
use puzzles::*;
#[macro_use]
extern crate scan_fmt;

/// Advent of Code 2022 in Rust
#[derive(Parser, Debug)]
#[command(author, version, about, long_about = None)]
struct Args {
    /// Day of the puzzle to run, e.g., 1
    day: u32,

    /// Part of the puzzle to run, e.g., 1 or 2
    part: u32,
}

fn solve_timed(day: u32, part: u32, f: fn() -> String) {
    let line = format!("Running Day {}, Part {}", day, part);
    println!("{}", String::from("=").repeat(line.len() + 4));
    println!("  {}", line);
    println!("{}", String::from("=").repeat(line.len() + 4));

    let start_time = Instant::now();
    let answer = f();
    let solve_time = start_time.elapsed();

    println!("Answer: {}", answer);
    println!(
        "Time to solve: {}.{} microseconds",
        solve_time.as_micros(),
        solve_time.subsec_nanos() % 1000
    );
}

fn main() {
    let args = Args::parse();

    match (args.day, args.part) {
        (d @ 1, p @ 1) => solve_timed(d, p, d01_1::solve),
        (d @ 1, p @ 2) => solve_timed(d, p, d01_2::solve),
        (d @ 2, p @ 1) => solve_timed(d, p, d02_1::solve),
        (d @ 2, p @ 2) => solve_timed(d, p, d02_2::solve),
        (d @ 3, p @ 1) => solve_timed(d, p, d03_1::solve),
        (d @ 3, p @ 2) => solve_timed(d, p, d03_2::solve),
        (d @ 4, p @ 1) => solve_timed(d, p, d04_1::solve),
        (d @ 4, p @ 2) => solve_timed(d, p, d04_2::solve),
        (d @ 5, p @ 1) => solve_timed(d, p, d05_1::solve),
        (d @ 5, p @ 2) => solve_timed(d, p, d05_2::solve),
        (d @ 6, p @ 1) => solve_timed(d, p, d06_1::solve),
        (d @ 6, p @ 2) => solve_timed(d, p, d06_2::solve),
        (d @ 7, p @ 1) => solve_timed(d, p, d07_1::solve),
        (d @ 7, p @ 2) => solve_timed(d, p, d07_2::solve),
        (d @ 8, p @ 1) => solve_timed(d, p, d08_1::solve),
        (d @ 8, p @ 2) => solve_timed(d, p, d08_2::solve),
        (d @ 9, p @ 1) => solve_timed(d, p, d09_1::solve),
        (d @ 9, p @ 2) => solve_timed(d, p, d09_2::solve),
        // (d @ 10, p @ 1) => solve_timed(d, p, d10_1::solve),
        // (d @ 10, p @ 2) => solve_timed(d, p, d10_2::solve),
        // (d @ 11, p @ 1) => solve_timed(d, p, d11_1::solve),
        // (d @ 11, p @ 2) => solve_timed(d, p, d11_2::solve),
        // (d @ 12, p @ 1) => solve_timed(d, p, d12_1::solve),
        // (d @ 12, p @ 2) => solve_timed(d, p, d12_2::solve),
        // (d @ 13, p @ 1) => solve_timed(d, p, d13_1::solve),
        // (d @ 13, p @ 2) => solve_timed(d, p, d13_2::solve),
        // (d @ 14, p @ 1) => solve_timed(d, p, d14_1::solve),
        // (d @ 14, p @ 2) => solve_timed(d, p, d14_2::solve),
        // (d @ 15, p @ 1) => solve_timed(d, p, d15_1::solve),
        // (d @ 15, p @ 2) => solve_timed(d, p, d15_2::solve),
        // (d @ 16, p @ 1) => solve_timed(d, p, d16_1::solve),
        // (d @ 16, p @ 2) => solve_timed(d, p, d16_2::solve),
        // (d @ 17, p @ 1) => solve_timed(d, p, d17_1::solve),
        // (d @ 17, p @ 2) => solve_timed(d, p, d17_2::solve),
        // (d @ 18, p @ 1) => solve_timed(d, p, d18_1::solve),
        // (d @ 18, p @ 2) => solve_timed(d, p, d18_2::solve),
        // (d @ 19, p @ 1) => solve_timed(d, p, d19_1::solve),
        // (d @ 19, p @ 2) => solve_timed(d, p, d19_2::solve),
        // (d @ 20, p @ 1) => solve_timed(d, p, d20_1::solve),
        // (d @ 20, p @ 2) => solve_timed(d, p, d20_2::solve),
        // (d @ 21, p @ 1) => solve_timed(d, p, d21_1::solve),
        // (d @ 21, p @ 2) => solve_timed(d, p, d21_2::solve),
        // (d @ 22, p @ 1) => solve_timed(d, p, d22_1::solve),
        // (d @ 22, p @ 2) => solve_timed(d, p, d22_2::solve),
        // (d @ 23, p @ 1) => solve_timed(d, p, d23_1::solve),
        // (d @ 23, p @ 2) => solve_timed(d, p, d23_2::solve),
        // (d @ 24, p @ 1) => solve_timed(d, p, d24_1::solve),
        // (d @ 24, p @ 2) => solve_timed(d, p, d24_2::solve),
        // (d @ 25, p @ 1) => solve_timed(d, p, d25_1::solve),
        // (d @ 25, p @ 2) => solve_timed(d, p, d25_2::solve),
        (d, p) => panic!("Invalid day and part ({}, {})", d, p),
    }
}
