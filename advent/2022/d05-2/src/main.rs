use std::io;
#[macro_use]
extern crate scan_fmt;

fn main() {
    // let mut stacks: Vec<Vec<char>> = vec![vec!['Z', 'N'], vec!['M', 'C', 'D'], vec!['P']];
    let mut stacks: Vec<Vec<char>> = vec![
        vec!['D', 'T', 'W', 'F', 'J', 'S', 'H', 'N'],
        vec!['H', 'R', 'P', 'Q', 'T', 'N', 'B', 'G'],
        vec!['L', 'Q', 'V'],
        vec!['N', 'B', 'S', 'W', 'R', 'Q'],
        vec!['N', 'D', 'F', 'T', 'V', 'M', 'B'],
        vec!['M', 'D', 'B', 'V', 'H', 'T', 'R'],
        vec!['D', 'B', 'Q', 'J'],
        vec!['D', 'N', 'J', 'V', 'R', 'Z', 'H', 'Q'],
        vec!['B', 'N', 'H', 'M', 'S'],
    ];
    for line in io::stdin().lines().map(|x| x.unwrap()) {
        let (quant, source, dest) =
            scan_fmt!(&line, "move {d} from {d} to {d}", usize, usize, usize).unwrap();

        let split_point = stacks[source - 1].len() - quant;
        let mut top = stacks[source - 1].split_off(split_point);
        stacks[dest - 1].append(&mut top);
    }

    print!("Answer for part 2: ");
    for stack in &stacks {
        print!("{}", stack.last().unwrap());
    }
    println!();
}
