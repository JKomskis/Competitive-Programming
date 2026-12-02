use std::io;

#[derive(Debug)]
struct Range {
    start: u64,
    end: u64
}

pub fn solve() -> String {
    let mut ranges: Vec<Range> = vec![];

    let mut ans = 0;
    for line in io::stdin().lines().map(|line| line.unwrap()) {
        if line.contains('-') {
            // Parse range
            let mut parts = line.split('-').map(|x| x.parse().unwrap());
            let start = parts.next();
            let end = parts.next();
            match (start, end) {
                (Some(s), Some(e)) => ranges.push(Range { start: s, end: e }),
                (_x, _y) => panic!("Range parsing failed")
            }

            // println!("Ranges: {:?}", ranges);
        }

        if let Ok(num) = line.parse::<u64>() {
            if ranges.iter().any(|range| { range.start <= num && num <= range.end }) {
                ans += 1;
            }
        }
    }

    ans.to_string()
}
