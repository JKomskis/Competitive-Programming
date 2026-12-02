use std::{cmp, collections::HashMap, io};

fn is_bit_set(n: u32, i: u32) -> bool {
    (n & (1 << i)) != 0
}

fn num_bits_set(n: u32) -> u32 {
    let mut bits_set = 0;
    let mut curr_value = n;
    while curr_value != 0 {
        if curr_value % 2 == 1 {
            bits_set += 1;
        }
        curr_value = curr_value >> 1;
    }
    bits_set
}

fn find_fewest_presses(buttons: &Vec<Vec<u32>>, needed_presses: &Vec<i32>, memo: &mut HashMap<Vec<i32>, u32>) -> u32 {
    if needed_presses.iter().all(|n| *n == 0) {
        return 0;
    }

    if let Some(val) = memo.get(needed_presses) {
        return *val;
    }

    let mut fewest = u32::MAX;
    // Check every combination of single button presses
    for i in 0..(2_u32.pow(buttons.len() as u32)) {
        let mut current_state = needed_presses.clone();
        for bit in 0..buttons.len() {
            if is_bit_set(i, bit as u32) {
                for button in &buttons[bit] {
                    current_state[*button as usize] -= 1;
                }
            }
        }

        // Check for illegal state
        if current_state.iter().any(|n| *n < 0) {
            continue;
        }

        // If all values in current_state are even, divide each in half and recurse
        if current_state.iter().all(|n| *n % 2 == 0) {
            let new_state = current_state.iter().map(|n| *n / 2).collect();
            let fewest_presses = find_fewest_presses(buttons, &new_state, memo);
            if fewest_presses != u32::MAX {
                fewest = cmp::min(fewest, 2 * fewest_presses + num_bits_set(i));
            }
        }
    }

    memo.insert(needed_presses.clone(), fewest);
    fewest
}

pub fn solve() -> String {
    let mut ans = 0;
    for line in io::stdin().lines().map(|line| line.unwrap()) {
        let parts: Vec<&str> = line.split_ascii_whitespace().collect();

        let mut buttons = vec![];
        for i in 1..parts.len()-1 {
            let button_wiring: Vec<u32> = parts[i]
                .strip_prefix("(").unwrap()
                .strip_suffix(")").unwrap()
                .split(",")
                .map(|n| n.parse().unwrap())
                .collect();
            buttons.push(button_wiring);
        }
        let needed_presses: Vec<i32> = parts[parts.len()-1]
            .strip_prefix("{").unwrap()
            .strip_suffix("}").unwrap()
            .split(",")
            .map(|n| n.parse().unwrap())
            .collect();

        // println!("{:?}, {:?}", button_states, buttons);

        let presses = find_fewest_presses(&buttons, &needed_presses, &mut HashMap::new());
        // println!("{}", presses);
        ans += presses;
    }

    ans.to_string()
}
