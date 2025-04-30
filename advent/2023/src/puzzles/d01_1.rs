use std::io;

pub fn solve() -> String {
    let mut ans = 0;

    for line in io::stdin().lines().map(|line| line.unwrap()) {
        let mut first_digit: Option<u32> = None;
        let mut last_digit: Option<u32> = None;

        for char in line.chars() {
            if let Some(digit) = char.to_digit(10) {
                if first_digit == None {
                    first_digit = Some(digit);
                }

                last_digit = Some(digit);
            }
        }

        let combined_val = first_digit.unwrap() * 10 + last_digit.unwrap();
        ans += combined_val;
    }

    return ans.to_string();
}
