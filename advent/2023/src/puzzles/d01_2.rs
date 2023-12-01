use std::io;

#[derive(Copy, Clone, Debug)]
struct Digit {
    text: &'static str,
    value: u32,
}

fn is_digit(str: &str, digits: &[Digit; 19]) -> Option<Digit> {
    for digit in digits {
        if str.starts_with(digit.text) {
            return Some(*digit);
        }
    }
    None
}

pub fn solve() -> String {
    let digits = [
        Digit {
            text: "one",
            value: 1,
        },
        Digit {
            text: "two",
            value: 2,
        },
        Digit {
            text: "three",
            value: 3,
        },
        Digit {
            text: "four",
            value: 4,
        },
        Digit {
            text: "five",
            value: 5,
        },
        Digit {
            text: "six",
            value: 6,
        },
        Digit {
            text: "seven",
            value: 7,
        },
        Digit {
            text: "eight",
            value: 8,
        },
        Digit {
            text: "nine",
            value: 9,
        },
        Digit {
            text: "0",
            value: 0,
        },
        Digit {
            text: "1",
            value: 1,
        },
        Digit {
            text: "2",
            value: 2,
        },
        Digit {
            text: "3",
            value: 3,
        },
        Digit {
            text: "4",
            value: 4,
        },
        Digit {
            text: "5",
            value: 5,
        },
        Digit {
            text: "6",
            value: 6,
        },
        Digit {
            text: "7",
            value: 7,
        },
        Digit {
            text: "8",
            value: 8,
        },
        Digit {
            text: "9",
            value: 9,
        },
    ];

    let mut sum = 0;

    for line in io::stdin().lines() {
        let line_str = line.unwrap();
        let line = line_str.as_bytes();

        let mut first_digit = None;
        let mut last_digit = None;

        for i in 0..line.len() {
            let substr = &line[i..];
            if let Some(digit_val) = is_digit(std::str::from_utf8(substr).unwrap(), &digits) {
                first_digit = Some(digit_val.value);
                break;
            }
        }

        for i in (0..line.len()).rev() {
            let substr = &line[i..];
            if let Some(digit_val) = is_digit(std::str::from_utf8(substr).unwrap(), &digits) {
                last_digit = Some(digit_val.value);
                break;
            }
        }

        let line_val = first_digit.unwrap() * 10 + last_digit.unwrap();

        // print!("{} ", line_val);

        sum += line_val;
    }

    sum.to_string()
}
