use std::io;

fn snafu_to_decimal(val: &str) -> i64 {
    let mut total = 0;
    let mut curr = 1;
    for c in val.chars().rev() {
        total += curr * match c {
            '2' => 2,
            '1' => 1,
            '0' => 0,
            '-' => -1,
            '=' => -2,
            x => panic!("Unexpected character {}", x)
        };
        curr *= 5
    }
    total
}

fn snafu_range(digits: u32) -> (i64, i64) {
    (-(5i64.pow(digits)/2), 5i64.pow(digits)/2)
}

fn decimal_to_snafu(mut val: i64) -> String {
    let mut digits = 0;
    while snafu_range(digits).1 < val {
        digits += 1;
    }
    
    let mut res = String::new();
    for digit in (0..digits).rev() {
        // println!("Digit: {}", digit);
        let mut found = false;
        for bit_val in -2..3 {
            let left = val - bit_val * 5i64.pow(digit);
            let next_range = snafu_range(digit);
            if next_range.0 <= left && left <= next_range.1 {
                // println!("  Bit val: {}", bit_val);
                let c = match bit_val {
                    -2 => '=',
                    -1 => '-',
                    0 => '0',
                    1 => '1',
                    2 => '2',
                    x => panic!("Unexpected value {}", x)
                };
                res.push(c);
                found = true;
                val = left;
                break;
            }
        }
        if !found {
            panic!("Couldn't find digit {} for val {}", digit, val);
        }
    }

    res
}

pub fn solve() -> String {
    let mut sum = 0;
    for line in io::stdin().lines().map(|x| x.unwrap()) {
        sum += snafu_to_decimal(&line);
    }

    println!("Sum: {}", sum);

    decimal_to_snafu(sum)
}