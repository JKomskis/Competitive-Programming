use std::io;

fn _print_arr(arr: &Vec<(usize, i32, i32)>) {
    print!("[");
    for (_, orig_val, _) in arr {
        print!("{}, ", orig_val);
    }
    println!("]");
    println!();
}

pub fn solve() -> String {
    let mut arr: Vec<(usize, i32)> = io::stdin().lines()
        .map(|x| x.unwrap().parse::<i32>().unwrap())
        .enumerate()
        .map(|(idx, val)| (idx, val))
        .collect();
    let arr_len = arr.len();

    // _print_arr(&arr);

    for i in 0..arr_len {
        let entry_idx = arr.iter().position(|(orig_idx, _)| *orig_idx == i).unwrap();
        let entry @ (_, val) = arr.remove(entry_idx);
        let final_idx = (entry_idx as i32 + val).rem_euclid(arr_len as i32 - 1);
        // println!("curr_idx: {}, final_idx: {}, val: {}", entry_idx, final_idx, val);
        arr.insert(final_idx as usize, entry);
        // _print_arr(&arr);
    }

    let zero_idx = arr.iter().position(|x| x.1 == 0).unwrap();
    let n1_idx = (zero_idx + 1000) % arr_len;
    let n2_idx = (zero_idx + 2000) % arr_len;
    let n3_idx = (zero_idx + 3000) % arr_len;
    println!("1000th: {}, 2000th: {}, 3000th: {}", arr[n1_idx].1, arr[n2_idx].1, arr[n3_idx].1);

    (arr[n1_idx].1 + arr[n2_idx].1 + arr[n3_idx].1).to_string()
}