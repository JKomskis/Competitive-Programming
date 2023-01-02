use nom::{
    bytes::complete::tag,
    character::complete::{digit1, alpha1, anychar},
    combinator::map_res,
    IResult, branch::alt,
};
use std::{collections::HashMap, io};

#[derive(Debug)]
enum Expression {
    Literal(i64),
    Add(String, String),
    Subtract(String, String),
    Multiply(String, String),
    Divide(String, String)
}

fn integer(s: &str) -> IResult<&str, u64> {
    map_res(digit1, |s: &str| s.parse::<u64>())(s)
}

fn integer_expression(s: &str) -> IResult<&str, Expression> {
    let (s, val) = integer(s)?;
    IResult::Ok((s, Expression::Literal(val as i64)))
}

fn binary_expression(s: &str) -> IResult<&str, Expression> {
    let (s, left) = alpha1(s)?;
    let (s, _) = tag(" ")(s)?;
    let (s, operator) = anychar(s)?;
    let (s, _) = tag(" ")(s)?;
    let (s, right) = alpha1(s)?;

    let expression = match operator {
        '+' => Expression::Add,
        '-' => Expression::Subtract,
        '*' => Expression::Multiply,
        '/' => Expression::Divide,
        x => panic!("Unknown operator {}", x)
    };
    IResult::Ok((s, expression(left.to_string(), right.to_string())))
}

fn expression(s: &str) -> IResult<&str, Expression> {
    alt((integer_expression, binary_expression))(s)
}

fn parse_line(s: &str) -> IResult<&str, (String, Expression)> {
    let (s, monkey) = alpha1(s)?;
    let (s, _) = tag(": ")(s)?;
    let (s, exp) = expression(s)?;


    IResult::Ok((s, (monkey.to_string(), exp)))
}

fn solve_for(monkeys: &HashMap<String, Expression>, s: &str, val: i64) -> i64 {
    match monkeys.get(s).unwrap() {
        Expression::Literal(_) => val,
        Expression::Add(left, right) => match(compute(monkeys, left), compute(monkeys, right)) {
            (Some(left_val), None) => solve_for(monkeys, right, val - left_val),
            (None, Some(right_val)) => solve_for(monkeys, left, val - right_val),
            _ => panic!("")
        },
        Expression::Subtract(left, right) => match(compute(monkeys, left), compute(monkeys, right)) {
            (Some(left_val), None) => solve_for(monkeys, right, left_val - val),
            (None, Some(right_val)) => solve_for(monkeys, left, val + right_val),
            _ => panic!("")
        },
        Expression::Multiply(left, right) => match(compute(monkeys, left), compute(monkeys, right)) {
            (Some(left_val), None) => solve_for(monkeys, right, val / left_val),
            (None, Some(right_val)) => solve_for(monkeys, left, val / right_val),
            _ => panic!("")
        },
        Expression::Divide(left, right) => match(compute(monkeys, left), compute(monkeys, right)) {
            (Some(left_val), None) => solve_for(monkeys, right, left_val / val),
            (None, Some(right_val)) => solve_for(monkeys, left, val * right_val),
            _ => panic!("")
        },
    }
}

fn compute(monkeys: &HashMap<String, Expression>, s: &str) -> Option<i64> {
    match monkeys.get(s).unwrap() {
        Expression::Literal(val) => {
            if s == "humn" {
                None
            } else {
                Some(*val)
            }
        },
        Expression::Add(left, right) => {
            let left_res = compute(monkeys, left);
            let right_res = compute(monkeys, right);
            match (left_res, right_res) {
                (Some(left_val), Some(right_val)) => Some(left_val + right_val),
                _ => None
            }
        },
        Expression::Subtract(left, right) => {
            let left_res = compute(monkeys, left);
            let right_res = compute(monkeys, right);
            match (left_res, right_res) {
                (Some(left_val), Some(right_val)) => Some(left_val - right_val),
                _ => None
            }
        },
        Expression::Multiply(left, right) => {
            let left_res = compute(monkeys, left);
            let right_res = compute(monkeys, right);
            match (left_res, right_res) {
                (Some(left_val), Some(right_val)) => Some(left_val * right_val),
                _ => None
            }
        },
        Expression::Divide(left, right) => {
            let left_res = compute(monkeys, left);
            let right_res = compute(monkeys, right);
            match (left_res, right_res) {
                (Some(left_val), Some(right_val)) => Some(left_val / right_val),
                _ => None
            }
        }
    }
}

pub fn solve() -> String {
    let mut monkeys = HashMap::new();
    for (monkey, exp) in io::stdin().lines().map(|x| parse_line(&x.unwrap()).unwrap().1) {
        monkeys.insert(monkey, exp);
    }

    let (left, right) = match monkeys.get("root").unwrap() {
        Expression::Literal(_) => panic!("Root should be a binary operator"),
        Expression::Add(left, right) => (left, right),
        Expression::Subtract(left, right) => (left, right),
        Expression::Multiply(left, right) => (left, right),
        Expression::Divide(left, right) => (left, right),
    };

    match (compute(&monkeys, left), compute(&monkeys, right)) {
        (Some(left_val), None) => solve_for(&monkeys, right, left_val),
        (None, Some(right_val)) => solve_for(&monkeys, left, right_val),
        _ => panic!("Unexpected left and right trees")
    }.to_string()
}
