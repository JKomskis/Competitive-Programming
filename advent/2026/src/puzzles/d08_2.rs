use std::{cmp::min, io};

fn start_to_step(seed: &String, start: i64, length: i64) -> String {
    // println!("Start to step: Start: {} Length: {}", start, length);
    let mut curr_length = seed.len() as i64;
    let mut curr_step = 0;
    while start > curr_length - 1 {
        curr_step += 1;
        curr_length += curr_step;
    }

    let mut ans = String::new();
    let mut remaining_length = length;
    let mut curr_start = start;
    while remaining_length > 0 {
        let (index, length_from_step) = if curr_step == 0 {
            let index = curr_start;
            let length_from_step = min(remaining_length, seed.len() as i64 - index);
            (index, length_from_step)
        } else {
            let index = curr_step - 1 - ((curr_length - 1) - curr_start);
            let length_from_step = min(remaining_length, curr_step - index);
            (index, length_from_step)
        };
        ans += step_to_start(seed, curr_step, index, length_from_step).as_str();
        remaining_length -= length_from_step;
        curr_step += 1;
        curr_length += curr_step;
        curr_start += length_from_step;
    }
    ans
}

fn step_to_start(seed: &String, step: i64, index: i64, length: i64) -> String {
    // println!(
    //     "Step to start: step: {}, index: {}, length: {}",
    //     step, index, length
    // );
    if step == 0 {
        return seed[index as usize..(index + length) as usize].to_string();
    }

    let beginning_of_step = (step - 1) * 2;
    let start = beginning_of_step - index - (length - 1);
    start_to_step(seed, start, length).chars().rev().collect()
}

pub fn solve() -> String {
    let mut buf = String::new();
    io::stdin().read_line(&mut buf).unwrap();
    let seed = String::from(buf.split(" ").last().unwrap().trim());

    io::stdin().read_line(&mut buf).unwrap();
    let start = buf
        .split(" ")
        .last()
        .unwrap()
        .trim()
        .parse::<i64>()
        .unwrap()
        - 1
        + 100000000000000;

    io::stdin().read_line(&mut buf).unwrap();
    let length = buf
        .split(" ")
        .last()
        .unwrap()
        .trim()
        .parse::<i64>()
        .unwrap();

    start_to_step(&seed, start, length)
}

/*

            abcde a cb edc caed ebcae cdebca accdebc deaccdeb bedeaccde acbedeaccd ceacbedeacc
index:      01234 5 67 891 1111 11111 222222 2222333 33333334 444444444 5555555555 66666666667
                         0 1234 56789 012345 6789012 34567890 123456789 0123456789 01234567890
step:          0  1 2   3   4     5     6       7       8         9         10         11

orig idx:         0 21 432 6543 87654 198765 1119876 11111987 111111198 1111111119 21111111111
                                      0      210     43210    6543210   876543210  09976543210


start: 59, length: 8
-> step: 10, index: 9, length: 1
   -> reverse(start: 9, length: 1)
      -> step: 3, index: 1, length: 1
         -> reverse(start: 3, length: 1)
            -> "d"
-> step: 11, index: 0, length: 7
   -> reverse(start: 14, length: 7)
      -> step: 4, index: 3, length: 1
         -> reverse(start: 3, length: 1)
            -> "d"
      -> step: 5, index: 0, length: 5
         -> reverse(start: 4, length: 5)
            -> step: 0, index: 4, length: 1
               -> "e"
            -> step: 1, index: 0, length: 1
               -> reverse(start: 0, length: 1)
                  -> "a"
            -> step: 2, index: 0, length: 2
               -> reverse(start: 1, length: 2)
                  -> "cb"
            -> step: 3, index: 0, length: 1
               -> reverse(start: 4, length: 1)
                  -> "e"
      -> step: 6, index: 0, length: 1
         -> reverse(start: 10, length: 1)
            -> step: 3, index: 2, length: 1
               -> reverse(start: 2, length: 1)
                  -> "c"

step_to_start(step, index, length):
    beginning_of_step = (step-1) + (step-1)
    start = beginning_of_step - index - (length-1)
*/
