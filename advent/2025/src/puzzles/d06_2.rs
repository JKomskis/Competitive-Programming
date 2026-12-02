use std::io;

use crate::util::grid::Grid;

pub fn solve() -> String {
    let mut input: Vec<String> = io::stdin().lines().map(|line| line.unwrap()).collect();
    let mut operators: Vec<String> = input[input.len()-1].split_ascii_whitespace().map(|s| s.to_string()).collect();

    // Add 1 to longest line so each line has an extra ' ' at the end
    // This means the transposed matrix will have an extra empty line at the end
    // Which is used to ensure the last product/sum is calculated
    let longest_line = input.iter().map(|line| line.len()).max().unwrap() + 1;
    for line in &mut input {
        while line.len() < longest_line {
            line.push(' ');
        }
    }

    input.pop();
    let grid_data: Vec<Vec<char>> = input.iter().map(|line| line.chars().collect()).collect();
    let grid = Grid::new(grid_data);
    let transposed = grid.transpose();

    // println!("{}", grid);
    // println!("{}", transposed);

    let mut ans = 0;

    let mut values = vec![];
    for i in 0..transposed.rows() {
        let line = transposed.get_row(i).unwrap().iter().collect::<String>();
        if line.trim().is_empty() {
            let col_total = match operators.first() {
                Some(op) if *op == "+" => values.iter().fold(0, |acc, e| acc + e),
                Some(op) if *op == "*" => values.iter().fold(1, |acc, e| acc * e),
                Some(x) => panic!("Unexpected operator: {}", x),
                None => panic!("Missing operator")
            };

            // println!("Values: {:?}, col total: {}", values, col_total);
            ans += col_total;

            operators.remove(0);
            values.clear();
        } else {
            values.push(line.trim().parse::<u64>().unwrap());
        }
    }

    ans.to_string()
}
