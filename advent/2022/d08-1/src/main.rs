use std::cmp::max;
use std::io;

fn main() {
    let mut trees = vec![];
    for line in io::stdin().lines().map(|x| x.unwrap()) {
        let mut row_heights: Vec<i32> = line.chars().map(|x| (x as i32) - ('0' as i32)).collect();
        row_heights.insert(0, -1);
        row_heights.push(-1);
        trees.push(row_heights);
    }
    trees.insert(0, vec![-1; trees[0].len()]);
    trees.push(vec![-1; trees[0].len()]);

    let mut prefix_max_left: Vec<Vec<i32>> = trees.to_vec();
    for r in 1..trees.len() - 1 {
        for c in 1..trees[0].len() - 1 {
            prefix_max_left[r][c] = max::<i32>(prefix_max_left[r][c], prefix_max_left[r][c - 1]);
        }
    }

    let mut prefix_max_right: Vec<Vec<i32>> = trees.to_vec();
    for r in 1..trees.len() - 1 {
        for c in (1..trees[0].len() - 1).rev() {
            prefix_max_right[r][c] = max::<i32>(prefix_max_right[r][c], prefix_max_right[r][c + 1]);
        }
    }

    let mut prefix_max_up: Vec<Vec<i32>> = trees.to_vec();
    for r in 1..trees.len() - 1 {
        for c in 1..trees[0].len() - 1 {
            prefix_max_up[r][c] = max::<i32>(prefix_max_up[r][c], prefix_max_up[r - 1][c]);
        }
    }

    let mut prefix_max_down: Vec<Vec<i32>> = trees.to_vec();
    for r in (1..trees.len() - 1).rev() {
        for c in 1..trees[0].len() - 1 {
            prefix_max_down[r][c] = max::<i32>(prefix_max_down[r][c], prefix_max_down[r + 1][c]);
        }
    }

    let mut total_visible: u32 = 0;
    for r in 1..trees.len() - 1 {
        for c in 1..trees[0].len() - 1 {
            let visible = (trees[r][c] > prefix_max_left[r][c - 1])
                || (trees[r][c] > prefix_max_right[r][c + 1])
                || (trees[r][c] > prefix_max_up[r - 1][c])
                || (trees[r][c] > prefix_max_down[r + 1][c]);
            if visible {
                total_visible += 1;
            }
        }
    }
    println!("Answer for part 1: {}", total_visible);
}
