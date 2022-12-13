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

impl Ord for PacketPart {
    fn cmp(&self, other: &Self) -> Ordering {
        match (self, other) {
            (PacketPart::Int(val1), PacketPart::Int(val2)) => val1.cmp(val2),
            (PacketPart::List(l1), PacketPart::List(l2)) => l1.cmp(l2),
            (PacketPart::Int(val1), PacketPart::List(_)) => {
                PacketPart::List(vec![PacketPart::Int(*val1)]).cmp(other)
            }
            (PacketPart::List(_), PacketPart::Int(val2)) => {
                self.cmp(&PacketPart::List(vec![PacketPart::Int(*val2)]))
            }
        }
    }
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

impl Eq for PacketPart {}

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
    let mut packets = vec![];
    for line in io::stdin().lines().map(|x| x.unwrap()) {
        if line.trim().is_empty() {
            continue;
        }
        let (_, pkt) = packet_part(&line).unwrap();
        packets.push(pkt);
    }
    let divider1 = PacketPart::List(vec![PacketPart::List(vec![PacketPart::Int(2)])]);
    packets.push(divider1.clone());
    let divider2 = PacketPart::List(vec![PacketPart::List(vec![PacketPart::Int(6)])]);
    packets.push(divider2.clone());

    packets.sort();
    for pkt in &packets {
        println!("{:?}", pkt);
    }
    ((packets.iter().position(|x| x == &divider1).unwrap() + 1)
        * (packets.iter().position(|x| x == &divider2).unwrap() + 1))
        .to_string()
}
