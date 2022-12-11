#[derive(Debug, Clone)]
struct Monkey {
    items: Vec<u64>,
    operation_fn: fn(u64) -> u64,
    test_fn: fn(u64) -> bool,
    true_monkey: usize,
    false_monkey: usize,
    num_inspections: usize,
}

pub fn solve() -> String {
    // let mut monkeys = vec![
    //     Monkey {
    //         items: vec![79, 98],
    //         operation_fn: |old| old * 19,
    //         test_fn: |val| (val % 23) == 0,
    //         true_monkey: 2,
    //         false_monkey: 3,
    //         num_inspections: 0,
    //     },
    //     Monkey {
    //         items: vec![54, 65, 75, 74],
    //         operation_fn: |old| old + 6,
    //         test_fn: |val| (val % 19) == 0,
    //         true_monkey: 2,
    //         false_monkey: 0,
    //         num_inspections: 0,
    //     },
    //     Monkey {
    //         items: vec![79, 60, 97],
    //         operation_fn: |old| old * old,
    //         test_fn: |val| (val % 13) == 0,
    //         true_monkey: 1,
    //         false_monkey: 3,
    //         num_inspections: 0,
    //     },
    //     Monkey {
    //         items: vec![74],
    //         operation_fn: |old| old + 3,
    //         test_fn: |val| (val % 17) == 0,
    //         true_monkey: 0,
    //         false_monkey: 1,
    //         num_inspections: 0,
    //     },
    // ];
    // let all_divisors = 23 * 19 * 13 * 17;
    let mut monkeys = vec![
        Monkey {
            items: vec![50, 70, 54, 83, 52, 78],
            operation_fn: |old| old * 3,
            test_fn: |val| (val % 11) == 0,
            true_monkey: 2,
            false_monkey: 7,
            num_inspections: 0,
        },
        Monkey {
            items: vec![71, 52, 58, 60, 71],
            operation_fn: |old| old * old,
            test_fn: |val| (val % 7) == 0,
            true_monkey: 0,
            false_monkey: 2,
            num_inspections: 0,
        },
        Monkey {
            items: vec![66, 56, 56, 94, 60, 86, 73],
            operation_fn: |old| old + 1,
            test_fn: |val| (val % 3) == 0,
            true_monkey: 7,
            false_monkey: 5,
            num_inspections: 0,
        },
        Monkey {
            items: vec![83, 99],
            operation_fn: |old| old + 8,
            test_fn: |val| (val % 5) == 0,
            true_monkey: 6,
            false_monkey: 4,
            num_inspections: 0,
        },
        Monkey {
            items: vec![98, 98, 79],
            operation_fn: |old| old + 3,
            test_fn: |val| (val % 17) == 0,
            true_monkey: 1,
            false_monkey: 0,
            num_inspections: 0,
        },
        Monkey {
            items: vec![76],
            operation_fn: |old| old + 4,
            test_fn: |val| (val % 13) == 0,
            true_monkey: 6,
            false_monkey: 3,
            num_inspections: 0,
        },
        Monkey {
            items: vec![52, 51, 84, 54],
            operation_fn: |old| old * 17,
            test_fn: |val| (val % 19) == 0,
            true_monkey: 4,
            false_monkey: 1,
            num_inspections: 0,
        },
        Monkey {
            items: vec![82, 86, 91, 79, 94, 92, 59, 94],
            operation_fn: |old| old + 7,
            test_fn: |val| (val % 2) == 0,
            true_monkey: 5,
            false_monkey: 3,
            num_inspections: 0,
        },
    ];
    let all_divisors = 11 * 7 * 3 * 5 * 17 * 13 * 19 * 2;

    for round in 1..10001 {
        // println!("Round {}\n{:#?}", round, monkeys);
        for idx in 0..monkeys.len() {
            // println!("Monkey {}", idx);
            let monkey = monkeys[idx].clone();
            for item in &monkey.items {
                let new_val = (monkey.operation_fn)(*item) % all_divisors;
                if (monkey.test_fn)(new_val) {
                    monkeys[monkey.true_monkey].items.push(new_val);
                    // println!("  {}->{} to monkey {}", item, new_val, monkey.true_monkey);
                } else {
                    monkeys[monkey.false_monkey].items.push(new_val);
                    // println!("  {}->{} to monkey {}", item, new_val, monkey.false_monkey);
                }
            }
            monkeys[idx].items.clear();
            monkeys[idx].num_inspections += monkey.items.len();
        }

        if round == 1 || round == 20 || (round % 1000) == 0 {
            println!("== After round {} ==", round);
            for (idx, monkey) in monkeys.iter().enumerate() {
                println!(
                    "Monkey {} inspected items {} times.",
                    idx, monkey.num_inspections
                );
            }
            println!();
        }
    }

    let mut inspections: Vec<usize> = monkeys.iter().map(|x| x.num_inspections).collect();
    inspections.sort_by(|a, b| b.cmp(a));
    println!("{:?}", inspections);

    (inspections[0] * inspections[1]).to_string()
}
