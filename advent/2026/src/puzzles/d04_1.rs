use std::{cmp::max, collections::HashSet, io, vec};

pub fn solve() -> String {
    let mut ans = 0;
    io::stdin()
        .lines()
        .map(|line| line.unwrap())
        .for_each(|line| {
            if line.trim().is_empty() {
                return;
            }

            // Count distinct letters, instructions must be at least this long
            let num_letters = line
                .chars()
                .filter(|c| c.is_alphabetic())
                .collect::<HashSet<char>>()
                .len();
            for i in max(num_letters, 1)..=line.len() {
                let mut instructions = vec![None; i];
                let mut instructions_idx = 0;

                let mut legal = true;
                for c in line.chars() {
                    if c.is_alphabetic() {
                        if instructions[instructions_idx] == None {
                            instructions[instructions_idx] = Some(c)
                        } else if let Some(ic) = instructions[instructions_idx]
                            && c != ic
                        {
                            legal = false;
                            break;
                        }
                    }
                    instructions_idx = (instructions_idx + 1) % instructions.len();
                }

                if legal {
                    ans += i;
                    break;
                }
            }
        });

    return ans.to_string();
}

/*
7373 -> too low
*/
