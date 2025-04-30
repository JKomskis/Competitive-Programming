use std::{collections::HashMap, io::stdin};

fn get_num_possibilities<'a>(
    record: &'a [char],
    runs: &'a [i32],
    memo: &mut HashMap<(&'a [char], &'a [i32]), i64>,
) -> i64 {
    // Base cases
    if let Some(val) = memo.get(&(record, runs)) {
        return *val;
    }

    if runs.is_empty() {
        if record.is_empty() || record.iter().all(|c| *c == '.' || *c == '?') {
            return 1;
        } else {
            return 0;
        }
    }

    if record.is_empty() && !runs.is_empty() {
        return 0;
    }

    // Case 1: Try to start the current run here
    let current_run_len = runs[0] as usize;
    let start_run_possibilities = if record.len() >= current_run_len
        && record[0..current_run_len]
            .iter()
            .all(|c| *c == '#' || *c == '?')
    {
        if record.len() == current_run_len {
            get_num_possibilities(&record[current_run_len..], &runs[1..], memo)
        } else if record[current_run_len] != '#' {
            get_num_possibilities(&record[current_run_len + 1..], &runs[1..], memo)
        } else {
            // There are too many #/? for this run
            0
        }
    } else {
        // There aren't enough consecutive #/? for this run
        0
    };

    // Case 2: Try to not start the current run here
    let not_start_run_possibilities = if record[0] == '.' || record[0] == '?' {
        get_num_possibilities(&record[1..], &runs, memo)
    } else {
        // Next character is a #, so we have to start a run
        0
    };

    memo.insert(
        (&record, &runs),
        start_run_possibilities + not_start_run_possibilities,
    );
    start_run_possibilities + not_start_run_possibilities
}

pub fn solve() -> String {
    let mut ans = 0;

    for line in stdin().lines().map(|line| line.unwrap()) {
        let parts: Vec<&str> = line.split_ascii_whitespace().collect();
        let record = parts[0];
        let runs: Vec<i32> = parts[1]
            .split(',')
            .map(|len| len.parse::<i32>().unwrap())
            .collect();

        let unfolded_record = vec![record].repeat(5).join("?");
        let unfolded_runs = runs.repeat(5);
        let mut memo = HashMap::new();
        let possibilities = get_num_possibilities(
            &mut unfolded_record.chars().collect::<Vec<char>>(),
            &unfolded_runs,
            &mut memo,
        );
        // println!("{} {:?}: {}", record, runs, possibilities);
        ans += possibilities;
    }

    ans.to_string()
}
