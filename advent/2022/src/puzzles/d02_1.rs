use std::io;

#[derive(PartialEq)]
enum RPS {
    Rock,
    Paper,
    Scissors,
}

fn rps_from_string(letter: &str) -> RPS {
    match letter {
        "A" => RPS::Rock,
        "X" => RPS::Rock,
        "B" => RPS::Paper,
        "Y" => RPS::Paper,
        "C" => RPS::Scissors,
        "Z" => RPS::Scissors,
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

struct Match(RPS, RPS);

fn score_match(m: &Match) -> u32 {
    let mut score: u32 = 0;
    score += match m.1 {
        RPS::Rock => 1,
        RPS::Paper => 2,
        RPS::Scissors => 3,
    };

    if m.0 == rps_beats(&m.1) {
        score += 6;
    } else if m.0 == m.1 {
        score += 3;
    } else {
        score += 0;
    }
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
            rps_from_string(self_char),
        ));
    }

    let total_score: u32 = matches.iter().map(score_match).sum();

    total_score.to_string()
}
