use std::{collections::HashMap, io};

pub fn solve() -> String {
    let mut ans = 0;
    for line in io::stdin().lines().map(|line| line.unwrap()) {
        let mut min_amounts = HashMap::from([("red", 0), ("green", 0), ("blue", 0)]);

        let game_sep = line.find(':').unwrap();

        for round in line[game_sep + 2..].split("; ") {
            for contents in round.split(", ") {
                let num_color_sep_idx = contents.find(' ').unwrap();
                let quantity = contents[0..num_color_sep_idx].parse::<u32>().unwrap();
                let color = &contents[num_color_sep_idx + 1..];

                if let Some(curr_value) = min_amounts.get_mut(color) {
                    *curr_value = std::cmp::max(*curr_value, quantity);
                }
            }
        }

        ans += min_amounts["red"] * min_amounts["green"] * min_amounts["blue"];
    }

    ans.to_string()
}
