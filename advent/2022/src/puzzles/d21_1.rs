use nom::{
    bytes::complete::tag,
    character::complete::{digit1, alpha1, anychar},
    combinator::map_res,
    IResult, branch::alt,
};
use std::{collections::HashMap, io};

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

fn compute(monkeys: &HashMap<String, Expression>, s: &str) -> i64 {
    match monkeys.get(s).unwrap() {
        Expression::Literal(val) => *val,
        Expression::Add(left, right) => compute(monkeys, left) + compute(monkeys, right),
        Expression::Subtract(left, right) => compute(monkeys, left) - compute(monkeys, right),
        Expression::Multiply(left, right) => compute(monkeys, left) * compute(monkeys, right),
        Expression::Divide(left, right) => compute(monkeys, left) / compute(monkeys, right),
    }
}

pub fn solve() -> String {
    let mut monkeys = HashMap::new();
    for (monkey, exp) in io::stdin().lines().map(|x| parse_line(&x.unwrap()).unwrap().1) {
        monkeys.insert(monkey, exp);
    }

    compute(&monkeys, "root").to_string()
}
