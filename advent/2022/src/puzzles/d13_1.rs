use nom::{
    branch::alt,
    bytes::complete::tag,
    character::complete::digit1,
    combinator::{map, map_res},
    multi::separated_list0,
    IResult,
};
use std::{cmp::Ordering, io};

#[derive(Debug, Clone)]
enum PacketPart {
    Int(i32),
    List(Vec<PacketPart>),
}

impl PartialOrd for PacketPart {
    fn partial_cmp(&self, other: &Self) -> Option<Ordering> {
        match (self, other) {
            (PacketPart::Int(val1), PacketPart::Int(val2)) => val1.partial_cmp(val2),
            (PacketPart::List(l1), PacketPart::List(l2)) => l1.partial_cmp(l2),
            (PacketPart::Int(val1), PacketPart::List(_)) => {
                PacketPart::List(vec![PacketPart::Int(*val1)]).partial_cmp(other)
            }
            (PacketPart::List(_), PacketPart::Int(val2)) => {
                self.partial_cmp(&PacketPart::List(vec![PacketPart::Int(*val2)]))
            }
        }
    }
}

impl PartialEq for PacketPart {
    fn eq(&self, other: &Self) -> bool {
        match (self, other) {
            (PacketPart::Int(val1), PacketPart::Int(val2)) => val1 == val2,
            (PacketPart::List(l1), PacketPart::List(l2)) => l1 == l2,
            (PacketPart::Int(val1), PacketPart::List(_)) => {
                PacketPart::List(vec![PacketPart::Int(*val1)]) == *other
            }
            (PacketPart::List(_), PacketPart::Int(val2)) => {
                *self == PacketPart::List(vec![PacketPart::Int(*val2)])
            }
        }
    }
}

fn integer(s: &str) -> IResult<&str, i32> {
    map_res(digit1, |s: &str| s.parse::<i32>())(s)
}

fn packet_part_integer(s: &str) -> IResult<&str, PacketPart> {
    map(integer, PacketPart::Int)(s)
}

fn packet_part_entry(s: &str) -> IResult<&str, PacketPart> {
    alt((packet_part_integer, packet_part))(s)
}

fn packet_part(s: &str) -> IResult<&str, PacketPart> {
    let (s, _) = tag("[")(s)?;
    let (s, parts) = separated_list0(tag(","), packet_part_entry)(s)?;
    let (s, _) = tag("]")(s)?;

    IResult::Ok((s, PacketPart::List(parts)))
}

pub fn solve() -> String {
    let mut answer = 0;
    let mut pair = 1;
    let mut iter = io::stdin().lines();
    while let (Some(Ok(l1)), Some(Ok(l2))) = (iter.next(), iter.next()) {
        let (_, p1) = packet_part(&l1).unwrap();
        let (_, p2) = packet_part(&l2).unwrap();

        println!("{:?}\n{:?}", p1, p2);
        if p1 <= p2 {
            println!("Right order");
            answer += pair;
        } else {
            println!("Wrong order");
        }

        iter.next();
        pair += 1;
    }
    answer.to_string()
}
