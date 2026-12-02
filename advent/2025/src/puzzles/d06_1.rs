use std::io;

pub fn solve() -> String {
    let input: Vec<String> = io::stdin().lines().map(|line| line.unwrap()).collect();
    let operators: Vec<&str> = input[input.len()-1].split_ascii_whitespace().collect();
    let mut col_totals: Vec<u64> = vec![];
    for i in 0..input.len()-1 {
        let row_vals: Vec<u64> = input[i]
            .split_ascii_whitespace()
            .map(|num| num.parse().unwrap()).collect();

        if i == 0 {
            col_totals = row_vals
        } else {
            for (idx, val) in row_vals.iter().enumerate() {
                match operators[idx] {
                    "*" => col_totals[idx] *= val,
                    "+" => col_totals[idx] += val,
                    x => panic!("Unexpected operator: {}", x)
                }
            }
        }
    }

    col_totals.iter().sum::<u64>().to_string()
}
