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

    let mut total_distance = 0;
    let mut current_pos = 'r';
    program.trim_end().chars().for_each(|c| {
        total_distance += distances[&current_pos][&c];
        current_pos = c;
    });

    total_distance.to_string()
}
