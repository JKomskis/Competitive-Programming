use std::io;

fn _print_arr(arr: &Vec<(usize, i64, i64)>) {
    print!("[");
    for (_, orig_val, _) in arr {
        print!("{}, ", orig_val);
    }
    println!("]");
    println!();
}

fn mix_array(arr: &mut Vec<(usize, i64)>) {
    let arr_len = arr.len();
    for i in 0..arr_len {
        let entry_idx = arr.iter().position(|(orig_idx, _)| *orig_idx == i).unwrap();
        let entry @ (_, val) = arr.remove(entry_idx);
        let final_idx = (entry_idx as i64 + val).rem_euclid(arr_len as i64 - 1);
        // println!("curr_idx: {}, final_idx: {}, _orig_val: {}, normalized_val: {}", entry_idx, final_idx, orig_val, normalized_val);
        arr.insert(final_idx as usize, entry);
        // _print_arr(&arr);
    }
}

pub fn solve() -> String {
    let mut arr: Vec<(usize, i64)> = io::stdin().lines()
        .map(|x| x.unwrap().parse::<i64>().unwrap())
        .enumerate()
        .map(|(idx, val)| (idx, val))
        .collect();
    let arr_len = arr.len();

    // Increase values
    let decryption_key = 811589153i64;
    arr = arr.iter().copied()
        .map(|(idx, val)| (idx, val * decryption_key))
        .collect();

    // _print_arr(&arr);

    for _ in 0..10 {
        mix_array(&mut arr);
        // _print_arr(&arr);
    }

    let zero_idx = arr.iter().position(|x| x.1 == 0).unwrap();
    let n1_idx = (zero_idx + 1000) % arr_len;
    let n2_idx = (zero_idx + 2000) % arr_len;
    let n3_idx = (zero_idx + 3000) % arr_len;
    println!("1000th: {}, 2000th: {}, 3000th: {}", arr[n1_idx].1, arr[n2_idx].1, arr[n3_idx].1);

    (arr[n1_idx].1 + arr[n2_idx].1 + arr[n3_idx].1).to_string()
}