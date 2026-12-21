use std::io;

use crate::puzzles::d11_1::{
    Condition::{GreaterThan, LessThan},
    Operation::Subtract,
};

enum Operation {
    Add,
    Subtract,
}

enum Condition {
    LessThan(i64),
    GreaterThan(i64),
}

struct Instruction {
    op: Operation,
    operand: i64,
    condition: Option<Condition>,
}

impl Instruction {
    pub fn execute(&self, acc: i64) -> i64 {
        if let Some(LessThan(x)) = &self.condition
            && acc >= *x
        {
            acc
        } else if let Some(GreaterThan(x)) = &self.condition
            && acc <= *x
        {
            acc
        } else {
            match &self.op {
                Operation::Add => acc + self.operand,
                Operation::Subtract => self.operand - acc,
            }
        }
    }
}

pub fn solve() -> String {
    let instructions = io::stdin()
        .lines()
        .map(|l| {
            let line = l.unwrap();
            let mut words = line.split(" ").skip(2);
            let mut instruction = Instruction {
                op: Operation::Add,
                operand: 0_i64,
                condition: None,
            };

            let mut word = words.next().unwrap();
            if word == "acc" {
                word = words.nth(1).unwrap();

                instruction.operand = word.parse().unwrap();
            } else {
                instruction.op = Subtract;
                instruction.operand = word.parse().unwrap();

                // Skip "- acc"
                words.nth(1);
            }

            // Skip "if acc" if present
            words.nth(1);

            if let Some(word) = words.next() {
                let condition_operand = words.next().unwrap().parse().unwrap();
                if word == "<" {
                    instruction.condition = Some(LessThan(condition_operand));
                } else {
                    instruction.condition = Some(GreaterThan(condition_operand));
                }
            }

            instruction
        })
        .collect::<Vec<Instruction>>();

    instructions
        .iter()
        .fold(2026, |acc, instr| instr.execute(acc))
        .to_string()
}
