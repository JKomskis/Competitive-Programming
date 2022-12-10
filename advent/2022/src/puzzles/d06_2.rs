use std::io;

pub fn solve() -> String {
    for line in io::stdin().lines().map(|x| x.unwrap()) {
        for i in 14..line.len() {
            let substr = &line[i - 14..i];
            let mut found_start = true;
            for (idx_s, c) in substr.chars().enumerate() {
                for (idx_e, c2) in substr.chars().enumerate() {
                    if idx_s != idx_e && c == c2 {
                        found_start = false;
                    }
                }
            }
            if found_start {
                return i.to_string();
            }
        }
    }
    panic!("Start not found")
}
