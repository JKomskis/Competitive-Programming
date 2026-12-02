use std::io;

pub fn solve() -> String {
    let mut ans = 0;
    let mut curr = 50;
    for line in io::stdin().lines().map(|line| line.unwrap()) {
        let dir = line.chars().next().unwrap();
        let amt: i32 = line[1..].parse().unwrap();

        match dir {
            'R' => curr += amt,
            'L' => curr -= amt,
            x => panic!("Unexpected char {}", x)
        }

        curr = curr % 100;

        if curr == 0 {
            ans += 1;
        }
    }

    ans.to_string()
}
