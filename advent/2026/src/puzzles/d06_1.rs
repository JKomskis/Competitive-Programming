use std::{
    collections::{HashMap, HashSet, VecDeque},
    io,
    // println,
};

pub fn solve() -> String {
    let mut adj_list = HashMap::new();
    io::stdin().lines().for_each(|line| {
        let line = line.unwrap();
        let mut parts = line.split('-');
        let source = parts.next().unwrap().parse::<i32>().unwrap();
        parts.next().unwrap().split(',').for_each(|n| {
            let dest = n.parse::<i32>().unwrap();
            adj_list
                .entry(source)
                .or_insert(HashSet::new())
                .insert(dest);
            adj_list
                .entry(dest)
                .or_insert(HashSet::new())
                .insert(source);
        });
    });
    // println!("{:?}", adj_list);

    let mut queue = VecDeque::new();
    for (key, val) in adj_list.iter() {
        if val.len() < 4 {
            queue.push_back(*key);
        }
    }

    let mut last = 0;
    while let Some(x) = queue.pop_front() {
        last = x;
        // println!("{}", x);
        let dests = adj_list.remove(&x).unwrap();
        for dest in dests {
            adj_list.get_mut(&dest).unwrap().remove(&x);
            if adj_list.get(&dest).unwrap_or(&HashSet::new()).len() == 3 {
                queue.push_back(dest);
            }
        }
    }

    last.to_string()
}
