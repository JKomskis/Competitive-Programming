use std::io;

#[derive(Debug, Clone, PartialEq, Eq)]
struct Cpu {
    program: Vec<Instruction>,
    cycle_num: u64,
    register: i32,
    curr_instruction: usize,
    cycles_left_for_instruction: u32,
}

impl Cpu {
    fn from(program: Vec<Instruction>) -> Cpu {
        let cycles_for_instruction = Cpu::get_cycles_for_instruction(&program[0]);
        Cpu {
            program,
            cycle_num: 1,
            register: 1,
            curr_instruction: 0,
            cycles_left_for_instruction: cycles_for_instruction,
        }
    }

    fn cycle(&mut self) {
        if self.cycles_left_for_instruction > 1 {
            self.cycles_left_for_instruction -= 1;
        } else {
            // Finish instruction and start next
            match self.program[self.curr_instruction] {
                Instruction::Addx(val) => self.register += val,
                Instruction::Noop() => (),
            }
            self.curr_instruction += 1;
            if !self.is_done() {
                self.cycles_left_for_instruction =
                    Cpu::get_cycles_for_instruction(&self.program[self.curr_instruction]);
            }
        }
        self.cycle_num += 1;
    }

    fn is_done(&self) -> bool {
        self.curr_instruction == self.program.len()
    }

    fn get_cycles_for_instruction(i: &Instruction) -> u32 {
        match i {
            Instruction::Addx(_) => 2,
            Instruction::Noop() => 1,
        }
    }
}

#[derive(Debug, Clone, Copy, Hash, PartialEq, Eq)]
enum Instruction {
    Addx(i32),
    Noop(),
}

fn parse_instruction(line: &str) -> Instruction {
    let mut words = line.split_ascii_whitespace();
    let inst = words.next().unwrap();
    match inst {
        "addx" => Instruction::Addx(words.next().unwrap().parse::<i32>().unwrap()),
        "noop" => Instruction::Noop(),
        _ => panic!("Unknown instruction {}", inst),
    }
}

pub fn solve() -> String {
    let program: Vec<Instruction> = io::stdin()
        .lines()
        .map(|x| parse_instruction(&x.unwrap()))
        .collect();

    let mut cpu = Cpu::from(program);
    let interested_cycles = [20, 60, 100, 140, 180, 220];
    let mut total = 0;
    while !cpu.is_done() {
        cpu.cycle();
        if interested_cycles.contains(&cpu.cycle_num) {
            println!("Cycle: {}, Register: {}", cpu.cycle_num, cpu.register);
            total += cpu.cycle_num as i32 * cpu.register;
        }
    }

    total.to_string()
}
