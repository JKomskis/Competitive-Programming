use std::io;
#[macro_use]
extern crate scan_fmt;

struct Range(u32, u32);

fn range_inside_range(outside: &Range, inside: &Range) -> bool {
    (outside.0 <= inside.0) && (outside.1 >= inside.1)
}

fn main() {
    let mut total: u32 = 0;
    for line in io::stdin().lines().map(|x| x.unwrap()) {
        let mut first = Range(0, 0);
        let mut second = Range(0, 0);
        (first.0, first.1, second.0, second.1) =
            scan_fmt!(&line, "{d}-{d},{d}-{d}", u32, u32, u32, u32).unwrap();

        if range_inside_range(&first, &second) || range_inside_range(&second, &first) {
            total += 1;
        }
    }

    println!("Answer for part 1: {}", total);
}
