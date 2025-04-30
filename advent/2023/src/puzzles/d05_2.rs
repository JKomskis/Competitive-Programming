use std::{
    cmp::{max, min},
    collections::VecDeque,
    fmt,
    io::stdin,
};

#[derive(Copy, Clone, Hash, PartialEq, Eq)]
struct Range {
    start: u64,
    end: u64,
}

impl fmt::Debug for Range {
    fn fmt(&self, f: &mut fmt::Formatter<'_>) -> fmt::Result {
        write!(f, "[{}, {}]", self.start, self.end)
    }
}

pub fn solve() -> String {
    let mut seed_ranges_str = String::new();
    stdin().read_line(&mut seed_ranges_str).unwrap();

    let seed_ranges_parts: Vec<u64> = seed_ranges_str
        .split_ascii_whitespace()
        .skip(1)
        .map(|seed_str| seed_str.parse::<u64>().unwrap())
        .collect();
    let sources: Vec<Range> = seed_ranges_parts
        .chunks(2)
        .map(|chunk| Range {
            start: chunk[0],
            end: chunk[0] + chunk[1] - 1,
        })
        .collect();

    let mut stages = vec![vec![]];
    for line in stdin().lines().skip(1).map(|line| line.unwrap()) {
        if line.is_empty() {
            stages.push(vec![]);
            continue;
        }

        let parts: Vec<&str> = line.split_ascii_whitespace().collect();
        let destination_start = parts[0].parse::<u64>();
        if let Ok(val) = destination_start {
            let source_start = parts[1].parse::<u64>().unwrap();
            let range_length = parts[2].parse::<u64>().unwrap();

            let dest_range = Range {
                start: destination_start.unwrap(),
                end: val + range_length - 1,
            };
            let source_range = Range {
                start: source_start,
                end: source_start + range_length - 1,
            };

            stages.last_mut().unwrap().push((source_range, dest_range));
        }
    }

    let mut ranges_to_process = VecDeque::from(sources);
    let mut next_ranges_to_process = VecDeque::new();

    for stage in &stages {
        println!("Ranges: {:?}", ranges_to_process);

        while let Some(orig_range) = ranges_to_process.pop_front() {
            let mut range_used = false;
            for (source_range, dest_range) in stage {
                if !(orig_range.end < source_range.start || orig_range.start > source_range.end) {
                    if orig_range.start < source_range.start {
                        let range_before = Range {
                            start: orig_range.start,
                            end: min(orig_range.end, source_range.start - 1),
                        };

                        println!("  Adding range before: {:?}", range_before);

                        ranges_to_process.push_front(range_before);
                    }

                    let range_inside = Range {
                        start: max(source_range.start, orig_range.start),
                        end: min(source_range.end, orig_range.end),
                    };
                    let translated_range_start =
                        dest_range.start + range_inside.start - source_range.start;
                    let translated_range_inside = Range {
                        start: translated_range_start,
                        end: translated_range_start + range_inside.end - range_inside.start,
                    };

                    println!(
                        "  Adding inside range: {:?} -> {:?}",
                        range_inside, translated_range_inside
                    );

                    next_ranges_to_process.push_back(translated_range_inside);

                    if orig_range.end > source_range.end {
                        let range_after = Range {
                            start: max(orig_range.start, source_range.end + 1),
                            end: orig_range.end,
                        };

                        println!("  Adding after range: {:?}", range_after);

                        ranges_to_process.push_front(range_after);
                    }

                    range_used = true;
                    break;
                }
            }

            if !range_used {
                next_ranges_to_process.push_back(orig_range);
            }
        }

        ranges_to_process.extend(&next_ranges_to_process);
        next_ranges_to_process.clear();
    }

    ranges_to_process
        .iter()
        .map(|range| range.start)
        .min()
        .unwrap()
        .to_string()
}
