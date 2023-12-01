use std::io;

pub fn solve() -> String {
    let mut sum = 0;

    for line in io::stdin().lines() {
        let line = line.unwrap();

        let mut first_digit = None;
        let mut last_digit = None;

        for c in line.chars() {
            if c.is_numeric() {
                if first_digit.is_none() {
                    first_digit = Some(c.to_digit(10).unwrap());
                }
                last_digit = Some(c.to_digit(10).unwrap());
            }
        }

        let line_val = first_digit.unwrap() * 10 + last_digit.unwrap();

        sum += line_val;
    }

    sum.to_string()
}
