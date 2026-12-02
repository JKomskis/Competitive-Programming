use std::{collections::HashMap, io};

fn find_num_paths(graph: &HashMap<String, Vec<String>>, src: &String, dst: &String) -> u32 {
    if src == dst {
        return 1;
    }

    let mut paths = 0;
    for neighbor in graph.get(src).unwrap_or(&vec![]) {
        paths += find_num_paths(graph, &neighbor, dst);
    }
    paths
}

pub fn solve() -> String {
    let mut graph = HashMap::new();
    for line in io::stdin().lines().map(|line| line.unwrap()) {
        let mut parts = line.split(": ");
        let source = parts.next().unwrap().to_string();
        let dests: Vec<String> = parts
            .next()
            .unwrap()
            .split(" ")
            .map(|s| s.to_string())
            .collect();
        graph.insert(source, dests);
    }

    find_num_paths(&graph, &"you".to_string(), &"out".to_string()).to_string()
}
