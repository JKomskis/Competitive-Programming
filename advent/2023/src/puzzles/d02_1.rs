use std::{collections::HashMap, io};

pub fn solve() -> String {
    let limits = HashMap::from([
        (String::from("red"), 12),
        (String::from("green"), 13),
        (String::from("blue"), 14),
    ]);

    let mut sum = 0;

    for (game, line) in io::stdin().lines().enumerate() {
        let line = line.unwrap();
        let mut game_possible = true;

        let contents_start = ": ";
        let contents = &line[line.find(contents_start).unwrap() + contents_start.len()..];
        for round in contents.split("; ") {
            for part in round.split(", ") {
                let (num, color) = scan_fmt!(part, "{d} {}", u32, String).unwrap();

                match limits.get(&color) {
                    Some(limit) => {
                        if num > *limit {
                            game_possible = false;
                            break;
                        }
                    }
                    None => {
                        panic!("Invalid color: {}", color)
                    }
                }
            }

            if !game_possible {
                break;
            }
        }

        if game_possible {
            sum += game + 1;
        }
    }

    sum.to_string()
}
