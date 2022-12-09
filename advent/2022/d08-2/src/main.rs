use std::cmp::max;
use std::io;

fn scenic_score(trees: &Vec<Vec<u32>>, r: usize, c: usize) -> u32 {
    let mut score = 1;

    let mut num_visible = 0;
    if c < trees[0].len() - 1 {
        for cc in (c + 1)..trees[0].len() {
            num_visible += 1;
            if trees[r][c] <= trees[r][cc] {
                break;
            }
        }
    }
    score *= num_visible;

    num_visible = 0;
    if c > 0 {
        for cc in (0..c).rev() {
            num_visible += 1;
            if trees[r][c] <= trees[r][cc] {
                break;
            }
        }
    }
    score *= num_visible;

    num_visible = 0;
    if r < trees.len() - 1 {
        for rr in (r + 1)..trees.len() {
            num_visible += 1;
            if trees[r][c] <= trees[rr][c] {
                break;
            }
        }
    }
    score *= num_visible;

    num_visible = 0;
    if r > 0 {
        for rr in (0..r).rev() {
            num_visible += 1;
            if trees[r][c] <= trees[rr][c] {
                break;
            }
        }
    }
    score *= num_visible;

    score
}

fn main() {
    let mut trees = vec![];
    for line in io::stdin().lines().map(|x| x.unwrap()) {
        let row_heights: Vec<u32> = line.chars().map(|x| (x as u32) - ('0' as u32)).collect();
        trees.push(row_heights);
    }

    let mut max_score = 0;
    for r in 0..trees.len() {
        for c in 0..trees[0].len() {
            max_score = max::<u32>(max_score, scenic_score(&trees, r, c));
        }
    }
    println!("Answer for part 2: {}", max_score);
}
