use std::{collections::HashMap, io::stdin};

type NodeName = [char; 3];

struct Node {
    _name: NodeName,
    left: NodeName,
    right: NodeName,
}

// Calculate the greatest common divisor using Euclidean algorithm
fn gcd(mut a: u64, mut b: u64) -> u64 {
    while b != 0 {
        let temp = b;
        b = a % b;
        a = temp;
    }
    a
}

// Calculate the least common multiple using gcd
fn lcm(a: u64, b: u64) -> u64 {
    if a == 0 || b == 0 {
        return 0;
    }
    a / gcd(a, b) * b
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

    let mut curr: Vec<[char; 3]> = rooms
        .keys()
        .filter(|name| name.last().unwrap() == &'A')
        .copied()
        .collect();

    let mut next_direction = directions.chars().cycle();
    let mut steps = 0_u64;
    // Based simulating the input, we can make some simplifying assumptions in the code
    // 1. Each start room will reach an end room at multiples of the directions string, i.e. steps % |directions| == 0 when at an end room
    // 2. After going from the start room to the end room in X steps, that ghost will return to the same end room every multiple of X steps
    // So, we just need to find the cycle length for each ghost, and find the lcm of the cycles
    let mut cycle_lengths = vec![0_u64; curr.len()];
    while !cycle_lengths.iter().all(|length| *length != 0) {
        let dir = next_direction.next();
        steps += 1;
        for (i, room) in curr.iter_mut().enumerate() {
            *room = match dir {
                Some('L') => rooms.get(room).unwrap().left,
                Some('R') => rooms.get(room).unwrap().right,
                x => panic!("Invalid next direction {:?}", x),
            };

            if room[2] == 'Z' {
                cycle_lengths[i] = steps;
                //     println!(
                //         "{} at end room {:?}. Step: {}, DirIdx: {}",
                //         _i,
                //         room,
                //         steps,
                //         steps as usize % directions.len()
                //     );
            }
        }
    }

    cycle_lengths
        .iter()
        .fold(1, |acc, &length| lcm(acc, length))
        .to_string()
}
