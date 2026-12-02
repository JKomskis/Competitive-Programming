use std::{cmp, io};

#[derive(Clone, Copy, Debug, PartialEq, Eq, PartialOrd, Ord)]
struct Range {
    start: u64,
    end: u64
}

pub fn solve() -> String {
    let mut ranges: Vec<Range> = vec![];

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

        }
        else {
            break;
        }
    }

    // println!("Ranges: {:?}", ranges);

    ranges.sort();

    let mut merged_ranges: Vec<Range> = vec![];

    let mut curr_range = ranges[0];
    let mut i = 1;
    while i < ranges.len() {
         if ranges[i].start <= curr_range.end {
            curr_range.end = cmp::max(curr_range.end, ranges[i].end);
         } else {
            merged_ranges.push(curr_range);
            curr_range = ranges[i];
         }
         i += 1;
    }
    merged_ranges.push(curr_range);

    // println!("Merged Ranges: {:?}", merged_ranges);

    merged_ranges.iter().map(|r| r.end - r.start + 1).sum::<u64>().to_string()
}
