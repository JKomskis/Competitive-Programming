use std::{collections::HashMap, io::stdin};

#[derive(Clone, Copy, PartialEq, Eq, PartialOrd, Ord, Debug, Hash)]
enum CardValue {
    J,
    Two,
    Three,
    Four,
    Five,
    Six,
    Seven,
    Eight,
    Nine,
    T,
    Q,
    K,
    A,
}

#[derive(Clone, Copy, PartialEq, Eq, PartialOrd, Ord, Debug)]
enum HandType {
    HighCard,
    OnePair,
    TwoPair,
    ThreeOfAKind,
    FullHouse,
    FourOfAKind,
    FiveOfAKind,
}

fn char_to_card_value(c: char) -> CardValue {
    match c {
        'A' => CardValue::A,
        'K' => CardValue::K,
        'Q' => CardValue::Q,
        'J' => CardValue::J,
        'T' => CardValue::T,
        '9' => CardValue::Nine,
        '8' => CardValue::Eight,
        '7' => CardValue::Seven,
        '6' => CardValue::Six,
        '5' => CardValue::Five,
        '4' => CardValue::Four,
        '3' => CardValue::Three,
        '2' => CardValue::Two,
        _ => panic!("Char does not map to a card value"),
    }
}

#[derive(PartialEq, Eq, PartialOrd, Ord, Debug)]
struct Hand {
    hand_type: HandType,
    cards: [CardValue; 5],
}

impl Hand {
    fn get_hand_type(cards: &[CardValue; 5]) -> HandType {
        let mut card_map = HashMap::new();
        for card in cards {
            *card_map.entry(card).or_insert(0_u32) += 1;
        }

        let joker_frequency = *card_map.get(&CardValue::J).unwrap_or(&0);
        card_map.remove(&CardValue::J);
        let max_frequency = *card_map.values().max().unwrap_or(&0) + joker_frequency;

        if max_frequency == 5 {
            // Five of a kind
            return HandType::FiveOfAKind;
        } else if max_frequency == 4 {
            return HandType::FourOfAKind;
        } else if card_map.len() == 2 && max_frequency == 3 {
            return HandType::FullHouse;
        } else if card_map.len() == 3 && max_frequency == 3 {
            return HandType::ThreeOfAKind;
        } else if card_map.len() == 3 && max_frequency == 2 {
            return HandType::TwoPair;
        } else if card_map.len() == 4 {
            return HandType::OnePair;
        } else {
            return HandType::HighCard;
        }
    }

    fn new(cards: [char; 5]) -> Hand {
        let card_values = cards.map(|c| char_to_card_value(c));
        Hand {
            hand_type: Hand::get_hand_type(&card_values),
            cards: card_values,
        }
    }
}

pub fn solve() -> String {
    let mut ans = 0;
    let mut hands_and_bets = vec![];
    for line in stdin().lines().map(|line| line.unwrap()) {
        let parts: Vec<&str> = line.split_ascii_whitespace().collect();
        hands_and_bets.push((
            Hand::new(
                parts[0][0..5]
                    .chars()
                    .collect::<Vec<char>>()
                    .try_into()
                    .unwrap(),
            ),
            parts[1].parse::<u32>().unwrap(),
        ));
    }

    hands_and_bets.sort();
    println!("Sorted:");
    for hand_and_bet in &hands_and_bets {
        println!("  {:?}", hand_and_bet);
    }

    for (idx, hand_and_bet) in hands_and_bets.iter().enumerate() {
        ans += (idx + 1) * hand_and_bet.1 as usize
    }

    ans.to_string()
}

// 255102715 too high
// 253657168 too high
