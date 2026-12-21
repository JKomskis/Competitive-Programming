use std::{
    collections::{BinaryHeap, HashMap, HashSet, VecDeque},
    io,
};

use crate::util::{grid::Grid, point::Point};

#[derive(Debug, Clone, Copy, Hash, PartialEq, Eq, PartialOrd, Ord)]
enum AdjacentRoom {
    RoomAbove,
    RoomBelow,
    RoomLeft,
    RoomRight,
}

impl AdjacentRoom {
    pub fn opposite(&self) -> AdjacentRoom {
        match self {
            AdjacentRoom::RoomAbove => AdjacentRoom::RoomBelow,
            AdjacentRoom::RoomBelow => AdjacentRoom::RoomAbove,
            AdjacentRoom::RoomLeft => AdjacentRoom::RoomRight,
            AdjacentRoom::RoomRight => AdjacentRoom::RoomLeft,
        }
    }

    pub fn offset(&self) -> Point {
        match self {
            AdjacentRoom::RoomAbove => Point::new(-1, 0),
            AdjacentRoom::RoomBelow => Point::new(1, 0),
            AdjacentRoom::RoomLeft => Point::new(0, -1),
            AdjacentRoom::RoomRight => Point::new(0, 1),
        }
    }
}

#[derive(Debug)]
struct Room {
    pub _room_name: String,
    pub recursive: Grid<char>,
    pub mundane: Grid<char>,
    // Does not count the step to move from one room to the next
    pub mundane_adj_list: HashMap<AdjacentRoom, HashMap<AdjacentRoom, i64>>,
}

impl Room {
    pub fn new(room_name: String, recursive: Grid<char>, mundane: Grid<char>) -> Room {
        let mut room = Room {
            _room_name: room_name,
            recursive,
            mundane,
            mundane_adj_list: HashMap::new(),
        };
        room.build_adj_list();
        room
    }

    fn point_to_adjacent_room_enum(&self, p: Point) -> AdjacentRoom {
        match p {
            Point { r, c: 0 } if r == self.mundane.rows() / 2 => AdjacentRoom::RoomLeft,
            Point { r: 0, c } if c == self.mundane.cols() / 2 => AdjacentRoom::RoomAbove,
            Point { r, c } if r == self.mundane.rows() / 2 && c == self.mundane.cols() - 1 => {
                AdjacentRoom::RoomRight
            }
            Point { r, c } if r == self.mundane.rows() - 1 && c == self.mundane.cols() / 2 => {
                AdjacentRoom::RoomBelow
            }
            p => panic!("Unexpected state: {:?}", p),
        }
    }

    fn build_adj_list(&mut self) {
        // BFS from each edge opening to find which other openings are accessible

        // Assumption: each room has an opening in the middle of each side
        assert!(
            self.mundane.rows() % 2 == 1,
            "Room has an even number of rows"
        );
        assert!(
            self.mundane.rows() == self.mundane.cols(),
            "Room is not square"
        );
        let half_row = self.mundane.rows() / 2;
        let half_col = self.mundane.cols() / 2;
        let starting_points = HashSet::from([
            Point::new(half_row, 0),
            Point::new(0, half_col),
            Point::new(half_row, self.mundane.cols() - 1),
            Point::new(self.mundane.rows() - 1, half_col),
        ]);
        for &starting_point in starting_points.iter() {
            assert!(
                *self.mundane.get(starting_point).unwrap() == '.',
                "Expected opening not found"
            );

            let mut adj_list = HashMap::new();
            let mut queue = VecDeque::from([(starting_point, 0)]);
            let mut visited = HashSet::new();
            while let Some((curr_point, curr_steps)) = queue.pop_front() {
                if visited.contains(&curr_point) {
                    continue;
                }

                visited.insert(curr_point);

                if starting_points.contains(&curr_point) && curr_point != starting_point {
                    adj_list.insert(self.point_to_adjacent_room_enum(curr_point), curr_steps);
                }

                for (neighbor_p, val) in self.mundane.cardinal_neighbors(curr_point, true) {
                    if *val == '.' && !visited.contains(&neighbor_p) {
                        queue.push_back((neighbor_p, curr_steps + 1));
                    }
                }
            }

            self.mundane_adj_list
                .insert(self.point_to_adjacent_room_enum(starting_point), adj_list);
        }
    }
}

#[derive(Debug, Clone, Copy, PartialEq, Eq)]
struct SearchState {
    room: Point,
    from_direction: AdjacentRoom,
    steps: i64,
}

impl SearchState {
    pub fn new(room: Point, from_direction: AdjacentRoom, steps: i64) -> SearchState {
        SearchState {
            room,
            from_direction,
            steps,
        }
    }
}

impl Ord for SearchState {
    fn cmp(&self, other: &Self) -> std::cmp::Ordering {
        other.steps.cmp(&self.steps)
    }
}

impl PartialOrd for SearchState {
    fn partial_cmp(&self, other: &Self) -> Option<std::cmp::Ordering> {
        Some(self.cmp(other))
    }
}

struct RoomDirectory {
    rooms: HashMap<String, Room>,
    // Room name + recursive expansion -> Room from -> Room to + steps
    recursive_adj_list: HashMap<(String, i32), HashMap<AdjacentRoom, HashMap<AdjacentRoom, i64>>>,
}

impl RoomDirectory {
    pub fn new(rooms: HashMap<String, Room>) -> RoomDirectory {
        let mut room_directory = RoomDirectory {
            rooms,
            recursive_adj_list: HashMap::new(),
        };

        room_directory.initialize_recursive_adj_list();
        room_directory
    }

    fn insert_into_recursive_adj_list(
        recursive_adj_list: &mut HashMap<
            (String, i32),
            HashMap<AdjacentRoom, HashMap<AdjacentRoom, i64>>,
        >,
        room_name: String,
        level: i32,
        from: AdjacentRoom,
        to: AdjacentRoom,
        steps: i64,
    ) {
        // println!(
        //     "Inserting: {}, {}, {:?}, {:?}, {}",
        //     room_name, level, from, to, steps
        // );
        recursive_adj_list
            .entry((room_name.clone(), level))
            .or_insert_with(|| HashMap::new())
            .entry(from)
            .or_insert_with(|| HashMap::new())
            .insert(to, steps);
    }

    // Hypothesis: In recursive mode, the entrance in the middle of each side only connects
    // to the entrances in the middle of the other sides
    // This simplifies the search because we can ignore all other entrances along the sides
    // of the room and treat the room as one unit during the recursive expansion search
    // We use asserts in this function to confirm that's the case, since the rest of the
    // program assumes this is true
    fn initialize_recursive_adj_list(&mut self) {
        for level in 0..=7 {
            // println!("Level {}", level);
            for (room_name, room) in self.rooms.iter() {
                // println!("Room {}", room_name);
                // (Cell location, coming from direction)
                let starting_states = [
                    (
                        Point::new(room.recursive.rows() / 2, 0),
                        AdjacentRoom::RoomLeft,
                    ),
                    (
                        Point::new(0, room.recursive.cols() / 2),
                        AdjacentRoom::RoomAbove,
                    ),
                    (
                        Point::new(room.recursive.rows() / 2, room.recursive.cols() - 1),
                        AdjacentRoom::RoomRight,
                    ),
                    (
                        Point::new(room.recursive.rows() - 1, room.recursive.cols() / 2),
                        AdjacentRoom::RoomBelow,
                    ),
                ];

                for (starting_state_room, starting_state_direction) in starting_states {
                    // println!(
                    //     "Start: {:?} {:?}",
                    //     starting_state_room, starting_state_direction
                    // );
                    let mut queue = BinaryHeap::from([SearchState::new(
                        starting_state_room,
                        starting_state_direction,
                        0_i64,
                    )]);
                    let mut visited = HashSet::new();

                    while let Some(SearchState {
                        room: curr_room,
                        from_direction: curr_direction,
                        steps: curr_steps,
                    }) = queue.pop()
                    {
                        if visited.contains(&(curr_room, curr_direction)) {
                            continue;
                        }

                        // println!(
                        //     "Curr: {:?}, {:?}, {}",
                        //     curr_room, curr_direction, curr_steps
                        // );

                        visited.insert((curr_room, curr_direction));

                        if curr_room.r == -1 || curr_room.r == room.recursive.rows() {
                            assert!(curr_room.c == room.recursive.cols() / 2);

                            let direction_to = if curr_room.r == -1 {
                                AdjacentRoom::RoomAbove
                            } else {
                                AdjacentRoom::RoomBelow
                            };

                            // Subtract 1 from curr_steps, because each time we add a new state
                            // we add 1 to advance to the next room. For the last room we don't
                            // need the last advance
                            Self::insert_into_recursive_adj_list(
                                &mut self.recursive_adj_list,
                                room_name.clone(),
                                level,
                                starting_state_direction,
                                direction_to,
                                curr_steps - 1,
                            );
                            continue;
                        } else if curr_room.c == -1 || curr_room.c == room.recursive.cols() {
                            assert!(curr_room.r == room.recursive.rows() / 2);

                            let direction_to = if curr_room.c == -1 {
                                AdjacentRoom::RoomLeft
                            } else {
                                AdjacentRoom::RoomRight
                            };

                            Self::insert_into_recursive_adj_list(
                                &mut self.recursive_adj_list,
                                room_name.clone(),
                                level,
                                starting_state_direction,
                                direction_to,
                                curr_steps - 1,
                            );
                            continue;
                        }

                        let empty_neighbors = HashMap::new();
                        let curr_room_name = room.recursive.get(curr_room).unwrap().to_string();
                        let neighbor_map = if level == 0 {
                            self.rooms
                                .get(&curr_room_name)
                                .unwrap()
                                .mundane_adj_list
                                .get(&curr_direction)
                                .unwrap()
                        } else {
                            self.recursive_adj_list
                                .get(&(curr_room_name.clone(), level - 1))
                                .and_then(|m| m.get(&curr_direction))
                                .or_else(|| Some(&empty_neighbors))
                                .unwrap()
                        };
                        for (neighbor_room_dir, steps) in neighbor_map {
                            let new_state = SearchState::new(
                                curr_room + neighbor_room_dir.offset(),
                                neighbor_room_dir.opposite(),
                                curr_steps + 1_i64 + (*steps as i64),
                            );
                            if !visited.contains(&(new_state.room, new_state.from_direction)) {
                                queue.push(new_state);
                            }
                        }
                    }
                }
            }
        }
    }

    pub fn search(&self, room_name: &String, level: i32) -> i64 {
        let room = self.rooms.get(room_name).unwrap();

        // Search from any entrance on the left to any exit on the right
        let mut queue = BinaryHeap::new();
        for r in 0..room.recursive.rows() {
            queue.push(SearchState::new(
                Point::new(r, 0),
                AdjacentRoom::RoomLeft,
                0,
            ));
        }
        let mut visited = HashSet::new();

        while let Some(SearchState {
            room: curr_room,
            from_direction: curr_direction,
            steps: curr_steps,
        }) = queue.pop()
        {
            if visited.contains(&(curr_room, curr_direction)) {
                continue;
            }

            visited.insert((curr_room, curr_direction));

            if curr_room.c == room.recursive.cols() {
                return curr_steps - 1;
            }

            let empty_neighbors = HashMap::new();
            let curr_room_name = room.recursive.get(curr_room).unwrap().to_string();
            let neighbor_map = self
                .recursive_adj_list
                .get(&(curr_room_name.clone(), level - 1))
                .and_then(|m| m.get(&curr_direction))
                .or_else(|| Some(&empty_neighbors))
                .unwrap();
            for (neighbor_room_dir, steps) in neighbor_map {
                let new_state = SearchState::new(
                    curr_room + neighbor_room_dir.offset(),
                    neighbor_room_dir.opposite(),
                    curr_steps + 1_i64 + (*steps as i64),
                );
                if !visited.contains(&(new_state.room, new_state.from_direction)) {
                    queue.push(new_state);
                }
            }
        }

        panic!("Path not found")
    }
}

pub fn solve() -> String {
    let mut rooms = HashMap::new();
    let mut line_iter = io::stdin().lines();

    while let Some(Ok(line)) = line_iter.next()
        && line.contains("Room")
    {
        let room_name = line.split("\"").nth(1).unwrap().to_string();

        line_iter.next();

        // Get recursive mode
        let mut recursive_chars = Vec::new();
        while let Some(Ok(line)) = line_iter.next()
            && !line.trim().is_empty()
        {
            recursive_chars.push(line.trim().chars().collect());
        }

        // Get mundane mode
        let mut mundane_chars = Vec::new();
        while let Some(Ok(line)) = line_iter.next()
            && !line.trim().is_empty()
        {
            mundane_chars.push(line.trim().chars().collect());
        }

        rooms.insert(
            room_name.clone(),
            Room::new(
                room_name,
                Grid::new(recursive_chars),
                Grid::new(mundane_chars),
            ),
        );

        // Skip next 2 empty lines
        line_iter.next();
    }

    // println!("{:?}", rooms);
    let room_directory = RoomDirectory::new(rooms);

    // println!("{:#?}", room_directory.recursive_adj_list);

    room_directory.search(&"T".to_string(), 8).to_string()
}
