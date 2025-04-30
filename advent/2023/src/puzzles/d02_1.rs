use std::{collections::HashMap, io};

pub fn solve() -> String {
    let max_amounts = HashMap::from([("red", 12), ("green", 13), ("blue", 14)]);

    let mut ans = 0;
    for line in io::stdin().lines().map(|line| line.unwrap()) {
        let mut possible = true;

        let game_sep = line.find(':').unwrap();
        let game_num = line[line.find(' ').unwrap() + 1..game_sep]
            .parse::<u32>()
            .unwrap();

        for round in line[game_sep + 2..].split("; ") {
            for contents in round.split(", ") {
                let num_color_sep_idx = contents.find(' ').unwrap();
                let quantity = contents[0..num_color_sep_idx].parse::<u32>().unwrap();
                let color = &contents[num_color_sep_idx + 1..];

                if quantity > max_amounts[color] {
                    possible = false;
                    break;
                }
            }

            if !possible {
                break;
            }
        }

        if possible {
            ans += game_num;
        }
    }

    ans.to_string()
}
