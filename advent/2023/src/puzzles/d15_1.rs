use std::io::stdin;

fn hash(str: &str) -> u32 {
    let mut hash = 0_u32;

    for char in str.chars() {
        let ascii_value = char as u8;
        hash += ascii_value as u32;
        hash *= 17;
        hash = hash % 256;
    }

    hash
}

pub fn solve() -> String {
    let mut line = String::new();
    stdin().read_line(&mut line).unwrap();

    line.split(',')
        .map(|step| hash(step))
        .sum::<u32>()
        .to_string()
}
