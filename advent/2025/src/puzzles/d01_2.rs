use std::io;

fn get_rotation_num(pos: i32) -> i32 {
    if pos > 0 {
        return pos / 100;
    } else {
        return ((pos as f64) / 100_f64).floor() as i32;
    }
}

pub fn solve() -> String {
    let mut ans = 0;
    let mut curr = 50;
    for line in io::stdin().lines().map(|line| line.unwrap()) {
        let dir = line.chars().next().unwrap();
        let amt: i32 = line[1..].parse().unwrap();

        let prev = curr;
        match dir {
            'R' => curr += amt,
            'L' => curr -= amt,
            x => panic!("Unexpected char {}", x)
        }

        let prev_rotnum = get_rotation_num(prev);
        let curr_rotnum = get_rotation_num(curr);

        let mut rotations = i32::abs_diff(curr_rotnum, prev_rotnum) as i32;
        if dir == 'L' && curr == (curr / 100) * 100 {
            rotations += 1;
        }
        if dir == 'L' && rotations > 0 && prev == (prev / 100) * 100 {
            rotations -= 1;
        }

        ans += rotations;
    }

    ans.to_string()
}
