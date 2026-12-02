use std::{collections::{HashMap, HashSet}, io};

#[derive(Debug, Clone, Copy)]
struct Paths {
    paths_with_neither: u64,
    paths_with_dac: u64,
    paths_with_fft: u64,
    paths_with_both: u64
}

impl Paths {
    pub fn new() -> Paths {
        Paths {
            paths_with_neither: 0,
            paths_with_dac: 0,
            paths_with_fft: 0,
            paths_with_both: 0
        }
    }
}

static EMPTY_VECTOR: Vec<String> = Vec::new();

fn dfs(graph: &HashMap<String, Vec<String>>, node: &String, visited: &mut HashSet<String>, topo_sort: &mut Vec<String>) {
    visited.insert(node.clone());
    for neighbor in graph.get(node).unwrap_or(&EMPTY_VECTOR) {
        if !visited.contains(neighbor) {
            dfs(graph, neighbor, visited, topo_sort);
        }
    }
    topo_sort.push(node.clone());
}

fn topo_sort(graph: &HashMap<String, Vec<String>>) -> Vec<String> {
    let mut visited = HashSet::new();
    let mut topo_sort = vec![];
    for node in graph.keys() {
        if !visited.contains(node) {
            dfs(graph, node, &mut visited, &mut topo_sort);
        }
    }
    topo_sort.reverse();
    topo_sort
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

    let topo_sort = topo_sort(&graph);
    let mut topo_sort_map = HashMap::new();
    for i in 0..topo_sort.len() {
        topo_sort_map.insert(topo_sort[i].clone(), i);
    }

    let mut path_info = vec![Paths::new(); topo_sort.len()];
    for i in (0..topo_sort.len()).rev() {
        // Special cases
        if topo_sort[i] == "out" {
            path_info[i].paths_with_neither = 1;
        } else if topo_sort[i] == "fft" {
            path_info[i].paths_with_fft = graph.get("fft").unwrap()
                .iter().fold(0, |acc, neighbor| {
                    acc + path_info[*topo_sort_map.get(neighbor).unwrap()].paths_with_neither
                });
            path_info[i].paths_with_both = graph.get("fft").unwrap()
                .iter().fold(0, |acc, neighbor| {
                    acc + path_info[*topo_sort_map.get(neighbor).unwrap()].paths_with_dac
                });
        } else if topo_sort[i] == "dac" {
            path_info[i].paths_with_dac = graph.get("dac").unwrap()
                .iter().fold(0, |acc, neighbor| {
                    acc + path_info[*topo_sort_map.get(neighbor).unwrap()].paths_with_neither
                });
            path_info[i].paths_with_both = graph.get("dac").unwrap()
                .iter().fold(0, |acc, neighbor| {
                    acc + path_info[*topo_sort_map.get(neighbor).unwrap()].paths_with_fft
                });
        } else {
            // Normal case
            path_info[i].paths_with_neither = graph.get(&topo_sort[i]).unwrap()
                .iter().fold(0, |acc, neighbor| {
                    acc + path_info[*topo_sort_map.get(neighbor).unwrap()].paths_with_neither
                });
            path_info[i].paths_with_dac = graph.get(&topo_sort[i]).unwrap()
                .iter().fold(0, |acc, neighbor| {
                    acc + path_info[*topo_sort_map.get(neighbor).unwrap()].paths_with_dac
                });
            path_info[i].paths_with_fft = graph.get(&topo_sort[i]).unwrap()
                .iter().fold(0, |acc, neighbor| {
                    acc + path_info[*topo_sort_map.get(neighbor).unwrap()].paths_with_fft
                });
            path_info[i].paths_with_both = graph.get(&topo_sort[i]).unwrap()
                .iter().fold(0, |acc, neighbor| {
                    acc + path_info[*topo_sort_map.get(neighbor).unwrap()].paths_with_both
                });
        }
    }

    path_info[*topo_sort_map.get("svr").unwrap()].paths_with_both.to_string()
}

/*
1506662500 - too low
 */