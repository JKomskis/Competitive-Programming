use nom::{
    bytes::complete::tag,
    character::complete::{digit1},
    combinator::map_res,
    IResult,
};
use std::{collections::HashMap, io, ops};

#[derive(Debug, Clone, Copy, PartialEq, Eq, PartialOrd, Ord, Hash)]
struct Blueprint {
    blueprint_num: u32,
    ore_robot_ore_cost: u32,
    clay_robot_ore_cost: u32,
    obsidian_robot_ore_cost: u32,
    obsidian_robot_clay_cost: u32,
    geode_robot_ore_cost: u32,
    geode_robot_obsidian_cost: u32
}

#[derive(Debug, Clone, Copy, PartialEq, Eq, PartialOrd, Ord, Hash)]
struct State {
    time_left: u32,
    num_ore: u32,
    num_clay: u32,
    num_obsidian: u32,
    num_geode: u32,
    num_ore_robots: u32,
    num_clay_robots: u32,
    num_obsidian_robots: u32,
    num_geode_robots: u32
}

impl ops::Add<State> for State {
    type Output = State;

    fn add(self, rhs: State) -> Self::Output {
        State {
            time_left: self.time_left + rhs.time_left,
            num_ore: self.num_ore + rhs.num_ore,
            num_clay: self.num_clay + rhs.num_clay,
            num_obsidian: self.num_obsidian + rhs.num_obsidian,
            num_geode: self.num_geode + rhs.num_geode,
            num_ore_robots: self.num_ore_robots + rhs.num_ore_robots,
            num_clay_robots: self.num_clay_robots + rhs.num_clay_robots,
            num_obsidian_robots: self.num_obsidian_robots + rhs.num_obsidian_robots,
            num_geode_robots: self.num_geode_robots + rhs.num_geode_robots
        }
    }
}

fn integer(s: &str) -> IResult<&str, u32> {
    map_res(digit1, |s: &str| s.parse::<u32>())(s)
}

fn parse_line(s: &str) -> IResult<&str, Blueprint> {
    let (s, _) = tag("Blueprint ")(s)?;
    let (s, blueprint_num) = integer(s)?;
    let (s, _) = tag(": Each ore robot costs ")(s)?;
    let (s, ore_robot_ore_cost) = integer(s)?;
    let (s, _) = tag(" ore. Each clay robot costs ")(s)?;
    let (s, clay_robot_ore_cost) = integer(s)?;
    let (s, _) = tag(" ore. Each obsidian robot costs ")(s)?;
    let (s, obsidian_robot_ore_cost) = integer(s)?;
    let (s, _) = tag(" ore and ")(s)?;
    let (s, obsidian_robot_clay_cost) = integer(s)?;
    let (s, _) = tag(" clay. Each geode robot costs ")(s)?;
    let (s, geode_robot_ore_cost) = integer(s)?;
    let (s, _) = tag(" ore and ")(s)?;
    let (s, geode_robot_obsidian_cost) = integer(s)?;
    let (s, _) = tag(" obsidian.")(s)?;


    IResult::Ok((s, Blueprint{
        blueprint_num,
        ore_robot_ore_cost,
        clay_robot_ore_cost,
        obsidian_robot_ore_cost,
        obsidian_robot_clay_cost,
        geode_robot_ore_cost,
        geode_robot_obsidian_cost
    }))
}

fn max_geodes(memo: &mut HashMap<State, u32>, blueprint: &Blueprint, state: State) -> u32 {
    if let Some(best) = memo.get(&state) {
        return *best;
    }
    if state.time_left == 0 {
        // println!("{:?}", state);
        return state.num_geode;
    }

    let delta_state = State {
        time_left: 0,
        num_ore: state.num_ore_robots,
        num_clay: state.num_clay_robots,
        num_obsidian: state.num_obsidian_robots,
        num_geode: state.num_geode_robots,
        num_ore_robots: 0,
        num_clay_robots: 0,
        num_obsidian_robots: 0,
        num_geode_robots: 0
    };

    // Recurse different actions
    let mut best = 0;
    if blueprint.geode_robot_ore_cost <= state.num_ore
        && blueprint.geode_robot_obsidian_cost <= state.num_obsidian {
        best = best.max(max_geodes(memo, blueprint, State {
            time_left: state.time_left - 1,
            num_ore: state.num_ore - blueprint.geode_robot_ore_cost,
            num_obsidian: state.num_obsidian - blueprint.geode_robot_obsidian_cost,
            num_geode_robots: state.num_geode_robots + 1,
            ..state
        } + delta_state));
        return best;
    }
    if blueprint.obsidian_robot_ore_cost <= state.num_ore
        && blueprint.obsidian_robot_clay_cost <= state.num_clay {
        best = best.max(max_geodes(memo, blueprint, State {
            time_left: state.time_left - 1,
            num_ore: state.num_ore - blueprint.obsidian_robot_ore_cost,
            num_clay: state.num_clay - blueprint.obsidian_robot_clay_cost,
            num_obsidian_robots: state.num_obsidian_robots + 1,
            ..state
        } + delta_state));
        return best;
    }
    if blueprint.clay_robot_ore_cost <= state.num_ore {
        best = best.max(max_geodes(memo, blueprint, State {
            time_left: state.time_left - 1,
            num_ore: state.num_ore - blueprint.clay_robot_ore_cost,
            num_clay_robots: state.num_clay_robots + 1,
            ..state
        } + delta_state));
    }
    if blueprint.ore_robot_ore_cost <= state.num_ore {
        best = best.max(max_geodes(memo, blueprint, State {
            time_left: state.time_left - 1,
            num_ore: state.num_ore - blueprint.ore_robot_ore_cost,
            num_ore_robots: state.num_ore_robots + 1,
            ..state
        } + delta_state));
    }    
    best = best.max(max_geodes(memo, blueprint, State {
        time_left: state.time_left - 1,
        ..state
    } + delta_state));

    memo.insert(state, best);
    best
}

pub fn solve() -> String {
    let blueprints: Vec<Blueprint> = io::stdin().lines().map(|x| parse_line(&x.unwrap()).unwrap().1).collect();

    let quality_levels: Vec<u32> = blueprints.iter().map(|x| {
        let mut memo = HashMap::new();
        max_geodes(&mut memo, x, State {
            time_left: 24,
            num_ore: 0,
            num_clay: 0,
            num_obsidian: 0,
            num_geode: 0,
            num_ore_robots: 1,
            num_clay_robots: 0,
            num_obsidian_robots: 0,
            num_geode_robots: 0 }) * x.blueprint_num
    }).collect();
    println!("{:?}", quality_levels);

    quality_levels.iter().sum::<u32>().to_string()
}
