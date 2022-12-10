use std::io;

#[derive(PartialEq, Clone, Copy)]
enum RPS {
    Rock,
    Paper,
    Scissors,
}

fn rps_from_string(letter: &str) -> RPS {
    match letter {
        "A" => RPS::Rock,
        "B" => RPS::Paper,
        "C" => RPS::Scissors,
        letter => panic!("Input {} invalid", letter),
    }
}

#[derive(PartialEq)]
enum End {
    Lose,
    Draw,
    Win,
}

fn end_from_string(letter: &str) -> End {
    match letter {
        "X" => End::Lose,
        "Y" => End::Draw,
        "Z" => End::Win,
        letter => panic!("Input {} invalid", letter),
    }
}

fn rps_beats(rps: &RPS) -> RPS {
    match rps {
        RPS::Rock => RPS::Scissors,
        RPS::Paper => RPS::Rock,
        RPS::Scissors => RPS::Paper,
    }
}

fn rps_loses(rps: &RPS) -> RPS {
    match rps {
        RPS::Rock => RPS::Paper,
        RPS::Paper => RPS::Scissors,
        RPS::Scissors => RPS::Rock,
    }
}

struct Match(RPS, End);

fn score_match(m: &Match) -> u32 {
    let mut score: u32 = 0;
    score += match m.1 {
        End::Lose => 0,
        End::Draw => 3,
        End::Win => 6,
    };

    let own_move = match m.1 {
        End::Lose => rps_beats(&m.0),
        End::Draw => m.0,
        End::Win => rps_loses(&m.0),
    };

    score += match own_move {
        RPS::Rock => 1,
        RPS::Paper => 2,
        RPS::Scissors => 3,
    };
    score
}

pub fn solve() -> String {
    let mut matches = Vec::new();
    for line in io::stdin().lines() {
        let line_str = line.unwrap();
        let mut words = line_str.split_ascii_whitespace();
        let opponent_char = words.next().unwrap();
        let self_char = words.next().unwrap();

        matches.push(Match(
            rps_from_string(opponent_char),
            end_from_string(self_char),
        ));
    }

    let total_score: u32 = matches.iter().map(score_match).sum();

    total_score.to_string()
}
