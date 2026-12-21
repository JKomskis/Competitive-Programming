use std::io;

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

#[derive(Debug, Clone, Copy, PartialEq, Eq, PartialOrd, Ord)]
struct Range {
    start: i64,
    length: i64,
}

impl Range {
    pub fn new(start: i64, length: i64) -> Range {
        Range { start, length }
    }

    pub fn end_inclusive(&self) -> i64 {
        &self.start + &self.length - 1
    }

    pub fn split(&self, split_point: i64) -> Vec<Range> {
        if self.start < split_point && split_point <= self.end_inclusive() {
            vec![
                Range::new(self.start, split_point - self.start),
                Range::new(split_point, self.end_inclusive() - split_point + 1),
            ]
        } else {
            vec![*self]
        }
    }
}

fn sort_and_merge(ranges: &mut Vec<Range>) {
    if ranges.is_empty() {
        return;
    }
    ranges.sort();

    let mut new_ranges = Vec::with_capacity(ranges.len());
    new_ranges.push(ranges[0]);
    for range_idx in 1..ranges.len() {
        let range = ranges[range_idx];
        let last_idx = new_ranges.len() - 1;
        if new_ranges[last_idx].end_inclusive() + 1 == range.start {
            new_ranges[last_idx].length += range.length;
        } else {
            new_ranges.push(range);
        }
    }
    *ranges = new_ranges;
}

impl Instruction {
    pub fn reverse_execute(&self, acc: Range) -> Range {
        match &self.op {
            Operation::Add => Range::new(acc.start - self.operand, acc.length),
            Operation::Subtract => Range::new(self.operand - acc.end_inclusive(), acc.length),
        }
    }

    pub fn matches_condition(&self, acc: i64) -> bool {
        match &self.condition {
            Some(Condition::GreaterThan(x)) => acc > *x,
            Some(Condition::LessThan(x)) => acc < *x,
            None => true,
        }
    }

    pub fn get_locations_for(&self, locations: &Vec<Range>) -> Vec<Range> {
        let mut new_locations = Vec::with_capacity(locations.len());
        for &location in locations {
            if let Some(cond) = &self.condition {
                let condition_operand = match cond {
                    Condition::LessThan(x) => *x,
                    Condition::GreaterThan(x) => *x + 1,
                };

                for subrange in location.split(condition_operand) {
                    // println!("Subrange: {:?}", subrange);
                    // Option 1: pass through acc if it doesn't meet the condition
                    if !self.matches_condition(subrange.start) {
                        new_locations.push(subrange);
                    }

                    // Option 2: Get argument that would lead to this new accumulator,
                    // and check if it matches the condition
                    let old_acc = self.reverse_execute(subrange);
                    // println!("old range: {:?}", old_acc);
                    let old_subranges = old_acc.split(condition_operand);
                    for old_subrange in old_subranges {
                        // println!("old subrange: {:?}", old_subrange);
                        if self.matches_condition(old_subrange.start) {
                            new_locations.push(old_subrange);
                        }
                    }
                }
            } else {
                new_locations.push(self.reverse_execute(location));
            }
        }
        sort_and_merge(&mut new_locations);
        new_locations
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
                instruction.op = Operation::Subtract;
                instruction.operand = word.parse().unwrap();

                // Skip "- acc"
                words.nth(1);
            }

            // Skip "if acc" if present
            words.nth(1);

            if let Some(word) = words.next() {
                let condition_operand = words.next().unwrap().parse().unwrap();
                if word == "<" {
                    instruction.condition = Some(Condition::LessThan(condition_operand));
                } else {
                    instruction.condition = Some(Condition::GreaterThan(condition_operand));
                }
            }

            instruction
        })
        .collect::<Vec<Instruction>>();

    let mut locations = Vec::from([Range::new(2026, 1)]);
    for instruction in instructions.iter().rev() {
        locations = instruction.get_locations_for(&locations);
        // println!("Locations: {:?}", locations.len());
        // if locations.len() < 66000 {
        //     locations.sort();
        //     println!("{:?}", locations);
        // }
    }

    locations
        .iter()
        .fold(0, |acc, r| acc + r.length)
        .to_string()
}
