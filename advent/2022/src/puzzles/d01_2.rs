use std::io;

pub fn solve() -> String {
    let mut elves = Vec::new();
    let mut cur_elf: u32 = 0;

    for line in io::stdin().lines() {
        let line = line.unwrap();

        if line.is_empty() {
            elves.push(cur_elf);
            cur_elf = 0;
        } else {
            cur_elf += line.parse::<u32>().unwrap();
        }
    }
    elves.push(cur_elf);

    elves.sort();
    elves.reverse();

    (elves[0] + elves[1] + elves[2]).to_string()
}
