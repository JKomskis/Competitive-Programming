use std::{
    collections::{HashSet, VecDeque},
    io,
    // println,
};

#[derive(Debug)]
enum Button {
    Append(i32),
    Multiply(i32),
    Divide(i32),
    Replace(i32, i32),
    Octal,
    Backspace,
}

fn process_button(mut curr_value: i32, button: &Button) -> i32 {
    let new_value = match button {
        Button::Append(x) => curr_value * 10 + x,
        Button::Multiply(x) => curr_value * x,
        Button::Divide(x) => curr_value / x,
        Button::Replace(x, y) => {
            // Special case: replace 0 with new value if needed
            if curr_value == 0 && *x == 0 {
                *y
            } else {
                let mut new_value = 0;
                let mut power = 0;

                while curr_value > 0 {
                    let digit = curr_value % 10;
                    if digit == *x {
                        new_value += *y * 10_i32.pow(power);
                    } else {
                        new_value += digit * 10_i32.pow(power);
                    }
                    power += 1;
                    curr_value /= 10;
                }

                new_value
            }
        }
        Button::Octal => {
            let mut oct = 0;
            let mut power = 0;
            while curr_value > 0 {
                oct += (curr_value % 8) * 10_i32.pow(power);

                curr_value /= 8;
                power += 1;
            }
            oct
        }
        Button::Backspace => curr_value / 10,
    };

    if new_value > 9999 {
        curr_value
    } else {
        new_value
    }
}

pub fn solve() -> String {
    let mut line = String::new();
    let _ = io::stdin().read_line(&mut line);
    let buttons = line
        .trim()
        .split(' ')
        .map(|token| {
            let token_content = &token[1..token.len() - 1];

            if token_content.chars().next().unwrap() == '*' {
                Button::Multiply(token_content[1..].parse().unwrap())
            } else if token_content.chars().next().unwrap() == '/' {
                Button::Divide(token_content[1..].parse().unwrap())
            } else if let Some(arrow_idx) = token_content.find("->") {
                Button::Replace(
                    token_content[0..arrow_idx].parse().unwrap(),
                    token_content[arrow_idx + 2..].parse().unwrap(),
                )
            } else if token_content == "oct" {
                Button::Octal
            } else if token_content == "bksp" {
                Button::Backspace
            } else {
                Button::Append(token_content.parse().unwrap())
            }
        })
        .collect::<Vec<Button>>();

    let mut possible_values = HashSet::from([0]);
    let mut curr_queue = VecDeque::from([0]);
    let mut next_queue = VecDeque::new();

    while !curr_queue.is_empty() {
        while let Some(x) = curr_queue.pop_front() {
            for button in &buttons {
                let new_value = process_button(x, button);
                // println!("{}, {:?}, {}", x, button, new_value);
                if !possible_values.contains(&new_value) {
                    next_queue.push_back(new_value);
                    possible_values.insert(new_value);
                }
            }
        }

        curr_queue = next_queue;
        next_queue = VecDeque::new();
        // println!("{:?}", curr_queue);
    }

    possible_values
        .iter()
        .fold(0, |acc, x| acc + *x)
        .to_string()
}
