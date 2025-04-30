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

struct Box<'a> {
    lenses: Vec<(&'a str, u8)>,
}

impl<'a> Box<'a> {
    fn new() -> Self {
        Self { lenses: vec![] }
    }

    fn add(&mut self, label: &'a str, focal_length: u8) {
        let find_res = self.lenses.iter_mut().find(|val| val.0 == label);
        if let Some(val) = find_res {
            val.1 = focal_length;
        } else {
            self.lenses.push((label, focal_length));
        }
    }

    fn remove(&mut self, label: &str) {
        let find_res = self.lenses.iter().enumerate().find(|val| val.1 .0 == label);
        if let Some((idx, _)) = find_res {
            self.lenses.remove(idx);
        }
    }
}

pub fn solve() -> String {
    let mut boxes = Vec::with_capacity(256);
    for _ in 0..256 {
        boxes.push(Box::new());
    }

    let mut line = String::new();
    stdin().read_line(&mut line).unwrap();

    for instruction in line.split(',') {
        let label_end = instruction.find(|c: char| !c.is_alphabetic()).unwrap();

        let label = &instruction[..label_end];
        let label_hash = hash(label) as usize;

        let op = *instruction.chars().nth(label_end).iter().next().unwrap();
        match op {
            '=' => {
                let focal_length = instruction[label_end + 1..].parse::<u8>().unwrap();
                boxes[label_hash].add(label, focal_length);
            }
            '-' => boxes[label_hash].remove(label),
            x => panic!("Unexpected character: {}", x),
        }
    }

    boxes
        .iter()
        .enumerate()
        .fold(0_usize, |acc, (box_idx, bx)| {
            acc + bx
                .lenses
                .iter()
                .enumerate()
                .fold(0_usize, |box_acc, (lens_idx, lens)| {
                    // println!(
                    //     "Box {} Lens {} Focal length {} ({})",
                    //     box_idx + 1,
                    //     lens_idx + 1,
                    //     lens.1,
                    //     lens.0
                    // );
                    box_acc + (box_idx + 1) * (lens_idx + 1) * lens.1 as usize
                })
        })
        .to_string()
}
