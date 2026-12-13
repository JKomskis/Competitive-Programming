use std::{collections::HashMap, io};

use crate::util::point::Point;

enum Instruction {
    At(Point),
    Offset(Point, String),
    Between(String, String),
}

fn find(
    instructions: &HashMap<String, Instruction>,
    locations: &mut HashMap<String, Point>,
    id: &str,
) -> Point {
    if let Some(loc) = locations.get(id) {
        return loc.clone();
    }

    let loc = match instructions.get(id).unwrap() {
        Instruction::At(point) => *point,
        Instruction::Offset(offset, from) => find(instructions, locations, from) + *offset,
        Instruction::Between(a, b) => {
            let a_loc = find(instructions, locations, a);
            let b_loc = find(instructions, locations, b);
            Point::new((a_loc.r + b_loc.r) / 2, (a_loc.c + b_loc.c) / 2)
        }
    };

    locations.insert(id.to_string(), loc.clone());

    loc
}

pub fn solve() -> String {
    let mut instructions = HashMap::new();

    io::stdin().lines().for_each(|l| {
        let line = l.unwrap();
        let mut parts = line.split(" ");
        let id = parts.next().unwrap().to_string();

        // Skip "is"
        let _ = parts.next();

        let part = parts.next().unwrap();
        let instruction = if part == "at" {
            let mut coords = parts.next().unwrap().split(",");
            Instruction::At(Point::new(
                coords.next().unwrap().parse().unwrap(),
                coords.next().unwrap().parse().unwrap(),
            ))
        } else if part == "between" {
            let a = parts.next().unwrap().to_string();

            // Skip "and"
            let _ = parts.next();

            let b = parts.next().unwrap().to_string();

            Instruction::Between(a, b)
        } else {
            let mut coords = part.split(",");

            // Skip "from"
            let _ = parts.next();

            let base = parts.next().unwrap().trim().to_string();
            Instruction::Offset(
                Point::new(
                    coords.next().unwrap().parse().unwrap(),
                    coords.next().unwrap().parse().unwrap(),
                ),
                base,
            )
        };

        instructions.insert(id, instruction);
    });

    let mut locations = HashMap::new();
    let loc = find(&instructions, &mut locations, "SHOVEL");

    format!("{},{}", loc.r, loc.c)
}
