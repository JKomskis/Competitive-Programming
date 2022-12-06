use std::io;
#[macro_use]
extern crate scan_fmt;

struct Range(u32, u32);

fn ranges_overlap(first: &Range, second: &Range) -> bool {
    ((first.0 <= second.0) && (second.0 <= first.1))
        || ((first.0 <= second.1) && (second.1 <= first.0))
        || ((second.0 <= first.0) && (first.0 <= second.1))
        || (second.0 <= first.1 && (first.1 <= second.1))
}

fn main() {
    let mut total: u32 = 0;
    for line in io::stdin().lines().map(|x| x.unwrap()) {
        let mut first = Range(0, 0);
        let mut second = Range(0, 0);
        (first.0, first.1, second.0, second.1) =
            scan_fmt!(&line, "{d}-{d},{d}-{d}", u32, u32, u32, u32).unwrap();

        if ranges_overlap(&first, &second) {
            total += 1;
        }
    }

    println!("Answer for part 2: {}", total);
}
