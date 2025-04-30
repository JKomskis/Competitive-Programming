use std::{collections::HashMap, io::stdin};

type NodeName = [char; 3];

struct Node {
    _name: NodeName,
    left: NodeName,
    right: NodeName,
}

pub fn solve() -> String {
    let mut directions = String::new();
    stdin().read_line(&mut directions).unwrap();
    directions.pop().unwrap(); // Remove newline

    let mut rooms = HashMap::new();
    for line in stdin().lines().skip(1).map(|line| line.unwrap()) {
        let parts: Vec<&str> = line.split_ascii_whitespace().collect();

        let name: NodeName = parts[0].chars().collect::<Vec<char>>().try_into().unwrap();
        let left: NodeName = parts[2]
            .chars()
            .skip(1)
            .take(3)
            .collect::<Vec<char>>()
            .try_into()
            .unwrap();
        let right: NodeName = parts[3]
            .chars()
            .take(3)
            .collect::<Vec<char>>()
            .try_into()
            .unwrap();

        rooms.insert(
            name,
            Node {
                _name: name,
                left,
                right,
            },
        );
    }

    let mut curr: NodeName = ['A', 'A', 'A'];
    let mut next_direction = directions.chars().cycle();
    let mut steps = 0;
    while curr != ['Z', 'Z', 'Z'] {
        curr = match next_direction.next() {
            Some('L') => rooms.get(&curr).unwrap().left,
            Some('R') => rooms.get(&curr).unwrap().right,
            x => panic!("Invalid next direction {:?}", x),
        };
        steps += 1;
    }

    steps.to_string()
}
