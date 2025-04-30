use std::io::stdin;

pub fn solve() -> String {
    let mut ans = 0_i64;
    for line in stdin().lines().map(|line| line.unwrap()) {
        let nums: Vec<i64> = line
            .split_ascii_whitespace()
            .rev()
            .map(|num| num.parse::<i64>().unwrap())
            .collect();

        // println!("{:?}", nums);

        let mut sums = vec![0_i64; nums.len()];
        sums[0] = nums[0];

        for i in 1..nums.len() {
            let mut diff = nums[i] - sums[0];
            sums[0] = nums[i];

            for j in 1..=i {
                let new_diff = diff - sums[j];
                sums[j] = diff;
                diff = new_diff;
            }

            // println!("{:?}", sums);
        }

        ans += sums.iter().sum::<i64>();
    }

    ans.to_string()
}
