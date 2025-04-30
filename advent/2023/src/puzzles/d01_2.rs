use std::io;

pub fn solve() -> String {
    let digit_strings = vec![
        "one", "two", "three", "four", "five", "six", "seven", "eight", "nine",
    ];

    let mut ans = 0;

    for line in io::stdin().lines().map(|line| line.unwrap()) {
        let mut next_digit_char_expected = vec![0; digit_strings.len()];

        let mut first_digit = None;
        let mut last_digit = None;

        for char in line.chars() {
            let mut curr_digit = None;
            if let Some(digit) = char.to_digit(10) {
                curr_digit = Some(digit);
            } else {
                for i in 0..digit_strings.len() {
                    if char
                        == digit_strings[i]
                            .chars()
                            .nth(next_digit_char_expected[i])
                            .unwrap()
                    {
                        next_digit_char_expected[i] += 1;

                        if next_digit_char_expected[i] == digit_strings[i].len() {
                            curr_digit = Some(i as u32 + 1);
                            next_digit_char_expected[i] = 0;
                        }
                    } else if char == digit_strings[i].chars().nth(0).unwrap() {
                        next_digit_char_expected[i] = 1;
                    } else {
                        next_digit_char_expected[i] = 0;
                    }
                }
            }

            if curr_digit != None {
                if first_digit == None {
                    first_digit = curr_digit;
                }

                last_digit = curr_digit;
            }
        }

        let combined_digits = first_digit.unwrap() * 10 + last_digit.unwrap();
        ans += combined_digits;
    }

    return ans.to_string();
}
