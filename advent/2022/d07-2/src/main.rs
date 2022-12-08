use std::io;
#[macro_use]
extern crate scan_fmt;

// Credits to https://github.com/wilkotom/AoC2022/blob/main/day07/src/main.rs and r/adventofcode for inspiration

enum Dentry {
    Dir { name: String, children: Vec<Dentry> },
    File { name: String, size: u64 },
}

fn get_dir_sizes(dir: &Dentry) -> Vec<u64> {
    let mut vec = vec![];
    do_get_dir_sizes(dir, &mut vec);
    vec
}

fn do_get_dir_sizes(dir: &Dentry, vec: &mut Vec<u64>) {
    let mut total: u64 = 0;
    if let Dentry::Dir { name: _, children } = dir {
        for child in children {
            match child {
                child_dir @ Dentry::Dir {
                    name: _,
                    children: _,
                } => {
                    do_get_dir_sizes(child_dir, vec);
                    total += vec.last().unwrap();
                }
                Dentry::File { name: _, size } => total += size,
            }
        }
    }
    vec.push(total);
}

fn main() {
    let mut dir_stack = vec![Dentry::Dir {
        name: String::from("/"),
        children: vec![],
    }];
    for line in io::stdin().lines().map(|x| x.unwrap()) {
        if line.starts_with("$ cd") {
            let cd_arg = &line[5..];
            if cd_arg == "/" { // Only happens at beginning, can ignore
            } else if cd_arg == ".." {
                let child = dir_stack.pop().unwrap();
                let parent = dir_stack.last_mut().unwrap();
                if let Dentry::Dir { name: _, children } = parent {
                    children.push(child);
                }
            } else {
                dir_stack.push(Dentry::Dir {
                    name: String::from(cd_arg),
                    children: vec![],
                });
            }

        // } else if line.starts_with("$ ls") { // We can ignore these lines
        // } else if line.starts_with("dir") {
        //     // We can ignore since we'll see a cd for this dir later
        } else {
            // File
            let (size, name) = scan_fmt_some!(&line, "{d} {}", u64, String);
            if let (Some(size), Some(name)) = (size, name) {
                if let Dentry::Dir { name: _, children } = dir_stack.last_mut().unwrap() {
                    children.push(Dentry::File { name, size });
                }
            }
            // let test = scan_fmt!(&line, "{}", String);
        }
    }
    while dir_stack.len() > 1 {
        let child = dir_stack.pop().unwrap();
        if let Dentry::Dir { name: _, children } = dir_stack.last_mut().unwrap() {
            children.push(child);
        }
    }
    let root = dir_stack.pop().unwrap();

    let dir_sizes = get_dir_sizes(&root);
    println!("{:?}", dir_sizes);

    let total_space = 70000000;
    let free_space_needed = 30000000;
    let total_space_used = dir_sizes.last().copied().unwrap();
    let unused_space = total_space - total_space_used;
    let space_to_free = free_space_needed - unused_space;

    println!(
        "Answer for part 1: {}",
        dir_sizes
            .iter()
            .copied()
            .filter(|&x| x >= space_to_free)
            .min()
            .unwrap()
    )
}
