use std::{collections::HashMap, io};

use z3::{Solver, ast::Real};

use crate::util::point::Point;

#[derive(Debug)]
enum Instruction {
    At(Point),
    Offset(Point, String),
    Between(String, String),
}

pub fn solve() -> String {
    let mut x_nodes = HashMap::new();
    let mut y_nodes = HashMap::new();
    let solver = Solver::new_for_logic("QF_LRA").unwrap();
    let real_2_node = Real::from_rational(2, 1);

    io::stdin().lines().for_each(|l| {
        let line = l.unwrap();
        let mut parts = line.split(" ");
        let id = parts.next().unwrap().to_string();

        // Skip "is"
        let _ = parts.next();

        let part = parts.next().unwrap();
        let instruction = if part == "at" {
            let mut coords = parts.next().unwrap().split(",");
            Instruction::At(Point::new(
                coords.next().unwrap().parse().unwrap(),
                coords.next().unwrap().parse().unwrap(),
            ))
        } else if part == "between" {
            let a = parts.next().unwrap().to_string();

            // Skip "and"
            let _ = parts.next();

            let b = parts.next().unwrap().to_string();

            Instruction::Between(a, b)
        } else {
            let mut coords = part.split(",");

            // Skip "from"
            let _ = parts.next();

            let base = parts.next().unwrap().trim().to_string();
            Instruction::Offset(
                Point::new(
                    coords.next().unwrap().parse().unwrap(),
                    coords.next().unwrap().parse().unwrap(),
                ),
                base,
            )
        };

        let x_node = x_nodes
            .entry(id.clone())
            .or_insert_with(|| Real::fresh_const(id.as_str()))
            .clone();
        let y_node = y_nodes
            .entry(id.clone())
            .or_insert_with(|| Real::fresh_const(id.as_str()))
            .clone();
        match instruction {
            Instruction::At(x) => {
                solver.assert(x_node.eq(Real::from_rational(x.r as i64, 1)));
                solver.assert(y_node.eq(Real::from_rational(x.c as i64, 1)));
            }
            Instruction::Offset(offset, base) => {
                let base_node_x = x_nodes
                    .entry(base.clone())
                    .or_insert_with(|| Real::fresh_const(base.as_str()))
                    .clone();
                let base_node_y = y_nodes
                    .entry(base.clone())
                    .or_insert_with(|| Real::fresh_const(base.as_str()))
                    .clone();

                solver.assert(x_node.eq(base_node_x + Real::from_rational(offset.r as i64, 1)));
                solver.assert(y_node.eq(base_node_y + Real::from_rational(offset.c as i64, 1)));
            }
            Instruction::Between(a, b) => {
                let a_node_x = x_nodes
                    .entry(a.clone())
                    .or_insert_with(|| Real::fresh_const(a.as_str()))
                    .clone();
                let b_node_x = x_nodes
                    .entry(b.clone())
                    .or_insert_with(|| Real::fresh_const(b.as_str()))
                    .clone();
                let a_node_y = y_nodes
                    .entry(a.clone())
                    .or_insert_with(|| Real::fresh_const(a.as_str()))
                    .clone();
                let b_node_y = y_nodes
                    .entry(b.clone())
                    .or_insert_with(|| Real::fresh_const(b.as_str()))
                    .clone();

                solver.assert(x_node.eq((a_node_x + b_node_x) / &real_2_node));
                solver.assert(y_node.eq((a_node_y + b_node_y) / &real_2_node));
            }
        }
    });

    let target_node_name = String::from("X");
    let solution = solver
        .check_and_get_model(
            [
                x_nodes.get(&target_node_name).unwrap(),
                y_nodes.get(&target_node_name).unwrap(),
            ],
            true,
        )
        .unwrap();

    format!(
        "{},{}",
        solution[0].approx_f64() as i32,
        solution[1].approx_f64() as i32
    )
}
