use std::collections::HashSet;
use std::collections::VecDeque;
use std::io;
use std::ops;

#[derive(Debug, Copy, Clone, PartialEq, Eq, Hash)]
struct Point(i32, i32);

impl ops::Add<Point> for Point {
    type Output = Point;

    fn add(self, rhs: Point) -> Self::Output {
        Point(self.0 + rhs.0, self.1 + rhs.1)
    }
}

pub fn solve() -> String {
    let mut map: Vec<Vec<char>> = vec![];
    let mut end = Point(0, 0);
    let mut queue = VecDeque::new();
    for (row, line) in io::stdin().lines().map(|x| x.unwrap()).enumerate() {
        map.push(line.chars().collect());
        if let Some(col) = line.find('S') {
            map[row][col] = 'a';
        }
        if let Some(col) = line.find('E') {
            end = Point(row as i32, col as i32);
            map[row][col] = 'z';
        }
        for (col, char) in line.chars().enumerate() {
            if char == 'a' {
                queue.push_back((
                    Point(row as i32, col as i32),
                    0,
                    (Point(row as i32, col as i32)),
                ));
            }
        }
    }

    let delta = [Point(-1, 0), Point(1, 0), Point(0, -1), Point(0, 1)];
    let mut visited = HashSet::new();
    while !queue.is_empty() {
        let (curr, dist, parent) = queue.pop_front().unwrap();
        // println!("{:?}, {}, {:?}", curr, dist, parent);
        if visited.contains(&(curr, parent)) {
            continue;
        }
        visited.insert((curr, parent));
        if curr == end {
            return dist.to_string();
        }
        for d in delta {
            let new_point = curr + d;
            // println!("  {:?}", new_point);
            if new_point.0 >= 0
                && new_point.0 < map.len() as i32
                && new_point.1 >= 0
                && new_point.1 < map[0].len() as i32
                && !visited.contains(&(new_point, parent))
                && ((map[new_point.0 as usize][new_point.1 as usize] as i32)
                    - (map[curr.0 as usize][curr.1 as usize] as i32)
                    <= 1)
            {
                queue.push_back((new_point, dist + 1, parent));
            }
        }
    }

    panic!("End point not found!")
}
