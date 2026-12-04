use std::{collections::HashMap, io};

pub fn solve() -> String {
    // Pre-calculate distances
    let waypoints = "roygbvroygbv";
    let mut distances: HashMap<char, HashMap<char, usize>> = HashMap::new();
    for i in 0..=5 {
        // start at each distinct waypoint
        let start = waypoints.chars().nth(i).unwrap();
        distances.insert(start, HashMap::new());
        for j in i + 1..=i + 6 {
            // iterate until we've seen each of the 6 waypoints
            let end = waypoints.chars().nth(j).unwrap();
            distances.get_mut(&start).unwrap().insert(end, j - i);
        }
    }

    let mut program = String::new();
    let _ = io::stdin().read_line(&mut program);
    let mut program_freqs = HashMap::new();
    program.trim_end().chars().for_each(|c| {
        program_freqs.insert(c, program_freqs.get(&c).unwrap_or(&0) + 1);
    });

    let mut current_pos = 'r';
    let mut total_distance = 0;
    while program_freqs.values().any(|v| *v > 0) {
        // Always stay on the same waypoint first
        total_distance += program_freqs.get(&current_pos).unwrap_or(&0) * 6;
        program_freqs.insert(current_pos, 0);

        // Then, go to the next letter furthest away
        let mut max_waypoint = current_pos;
        let mut max_distance = 0;
        for (next_waypoint, next_dist) in distances.get(&current_pos).unwrap() {
            if *next_dist > max_distance && program_freqs.get(next_waypoint).unwrap_or(&0) > &0 {
                max_waypoint = *next_waypoint;
                max_distance = *next_dist;
            }
        }

        if max_distance > 0 {
            let freq = program_freqs.get_mut(&max_waypoint).unwrap();
            *freq = *freq - 1;
            total_distance += max_distance;
            current_pos = max_waypoint;
        }
    }

    total_distance.to_string()
}
