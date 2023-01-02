use nom::{
    branch::alt,
    bytes::complete::tag,
    character::complete::{alpha1, digit1},
    combinator::map_res,
    multi::separated_list1,
    IResult,
};
use std::{
    cmp::{max, min},
    collections::HashMap,
    io,
    ops::{BitAnd, BitOr},
};

fn integer(s: &str) -> IResult<&str, i32> {
    map_res(digit1, |s: &str| s.parse::<i32>())(s)
}

fn parse_line(s: &str) -> IResult<&str, (&str, u32, Vec<&str>)> {
    let (s, _) = tag("Valve ")(s)?;
    let (s, valve) = alpha1(s)?;
    let (s, _) = tag(" has flow rate=")(s)?;
    let (s, flow_rate) = integer(s)?;
    let (s, _) = alt((
        tag("; tunnels lead to valves "),
        tag("; tunnel leads to valve "),
    ))(s)?;
    let (s, neighbors) = separated_list1(tag(", "), alpha1)(s)?;

    IResult::Ok((s, (valve, flow_rate as u32, neighbors)))
}

fn _as_bits(n: u32) -> String {
    let mut bits = String::new();
    for i in (0..u32::BITS).rev() {
        bits.push(if n.bitand(1 << i) == 0 { '0' } else { '1' });
    }
    bits
}

fn travel(
    memo: &mut HashMap<(String, u32, i32), u32>,
    flow_rates: &HashMap<String, u32>,
    dist: &HashMap<(String, String), u32>,
    mapping: &HashMap<String, u32>,
    curr: &String,
    mask: u32,
    time_left: i32,
) -> u32 {
    if memo.contains_key(&(curr.to_string(), mask, time_left)) {
        return *memo.get(&(curr.to_string(), mask, time_left)).unwrap();
    }
    // Went over time, disallowed
    if time_left < 0 {
        return 0;
    }
    // let mask_as_string = as_bits(mask);
    // println!(
    //     "travel: curr: {}, mask: {}, time_left: {}",
    //     curr,
    //     &mask_as_string[(mask_as_string.len() - mapping.len())..],
    //     time_left
    // );
    // All nodes visited
    if mask == u32::MAX {
        return 0;
    }

    let mut res = 0;
    for (next_dest, next_dest_bit_index) in mapping {
        if next_dest == curr {
            continue;
        }
        if mask.bitand(1 << next_dest_bit_index) != 0 {
            continue;
        }

        let new_time_left = time_left
            - 1
            - *dist
                .get(&(curr.to_string(), next_dest.to_string()))
                .unwrap() as i32;
        if new_time_left >= 0 {
            res = max(
                res,
                travel(
                    memo,
                    flow_rates,
                    dist,
                    mapping,
                    next_dest,
                    mask.bitor(1 << next_dest_bit_index),
                    new_time_left,
                ) + (flow_rates.get(next_dest).unwrap() * (new_time_left as u32)),
            );
        }
    }

    // println!(
    //     "travel: curr: {}, mask: {}, time_left: {}, res: {}",
    //     curr,
    //     &mask_as_string[(mask_as_string.len() - mapping.len())..],
    //     time_left,
    //     res
    // );
    memo.insert((curr.to_string(), mask, time_left), res);
    res
}

pub fn solve() -> String {
    let mut flow_rates: HashMap<String, u32> = HashMap::new();
    let mut dist: HashMap<(String, String), u32> = HashMap::new();
    let mut mapping: HashMap<String, u32> = HashMap::new();
    for line in io::stdin().lines().map(|x| x.unwrap()) {
        let (valve, flow_rate, neighbors) = parse_line(&line).unwrap().1;
        flow_rates.insert(String::from(valve), flow_rate);
        if flow_rate > 0 {
            mapping.insert(String::from(valve), mapping.len() as u32);
        }

        for neighbor in neighbors {
            dist.insert((String::from(valve), String::from(neighbor)), 1);
            dist.insert((String::from(neighbor), String::from(valve)), 1);
        }
    }

    for i in flow_rates.keys() {
        dist.insert((i.to_string(), i.to_string()), 0);
    }
    for k in flow_rates.keys() {
        for i in flow_rates.keys() {
            for j in flow_rates.keys() {
                let i_to_j = dist.get(&(i.to_string(), j.to_string())).unwrap_or(&1000);
                let i_to_k = dist.get(&(i.to_string(), k.to_string())).unwrap_or(&1000);
                let k_to_j = dist.get(&(k.to_string(), j.to_string())).unwrap_or(&1000);
                dist.insert(
                    (i.to_string(), j.to_string()),
                    min(*i_to_j, i_to_k + k_to_j),
                );
            }
        }
    }
    // println!("{:?}", dist);

    let mask = u32::MAX << mapping.len() as u32;
    let mut memo = HashMap::new();
    let mut ans = 0;
    let max_mask = 1 << mapping.len();
    for i in 0..max_mask {
        let you = mask.bitor(i);
        let elephant = mask.bitor(!i);
        ans = max(
            ans,
            travel(
                &mut memo,
                &flow_rates,
                &dist,
                &mapping,
                &String::from("AA"),
                you,
                26,
            ) + travel(
                &mut memo,
                &flow_rates,
                &dist,
                &mapping,
                &String::from("AA"),
                elephant,
                26,
            ),
        );
    }

    ans.to_string()
}
