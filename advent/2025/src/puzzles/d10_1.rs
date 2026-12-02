use std::{cmp, io};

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

fn find_fewest_presses(button_states: u32, buttons: &Vec<Vec<u32>>) -> u32 {
    let mut fewest = u32::MAX;
    // Check every combination of single button presses
    for i in 0..(2_u32.pow(buttons.len() as u32)) {
        let mut current_state = button_states;
        for bit in 0..buttons.len() {
            if is_bit_set(i, bit as u32) {
                for button in &buttons[bit] {
                    current_state ^= 1 << button;
                }
            }
        }

        // println!("current state: {} i: {}", current_state, i);
        if current_state == 0 {
            fewest = cmp::min(fewest, num_bits_set(i));
        }
    }

    fewest
}

pub fn solve() -> String {
    let mut ans = 0;
    for line in io::stdin().lines().map(|line| line.unwrap()) {
        let parts: Vec<&str> = line.split_ascii_whitespace().collect();

        let mut button_states = 0;
        parts[0]
            .strip_prefix("[").unwrap()
            .strip_suffix("]").unwrap()
            .chars()
            .rev()
            .for_each(|c| {
               button_states = button_states << 1;
               if c == '#' {
                button_states |= 1;
               }
            });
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

        // println!("{}, {:?}", button_states, buttons);

        let presses = find_fewest_presses(button_states, &buttons);
        // println!("{}", presses);
        ans += presses;
    }

    ans.to_string()
}
