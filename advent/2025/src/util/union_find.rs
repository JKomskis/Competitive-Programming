use std::mem::swap;

pub struct UnionFind {
    parent: Vec<u32>,
    size: Vec<u32>
}

impl UnionFind {
    pub fn new(size: u32) -> UnionFind {
        let mut parent = vec![0; size as usize];
        for i in 0..size {
            parent[i as usize] = i;
        }

        UnionFind {
            parent: parent,
            size: vec![1; size as usize]
        }
    }

    pub fn find_set(&mut self, v: u32) -> u32 {
        if v == self.parent[v as usize] {
            return v;
        }
        self.parent[v as usize] = self.find_set(self.parent[v as usize]);
        self.parent[v as usize]
    }

    pub fn union_sets(&mut self, mut u: u32, mut v: u32) {
        u = self.find_set(u);
        v = self.find_set(v);

        if u != v {
            if self.size[u as usize] < self.size[v as usize] {
                swap(&mut u, &mut v);
            }
            self.parent[v as usize] = u;
            self.size[u as usize] += self.size[v as usize];
        }
    }

    pub fn get_sizes(&self) -> Vec<u32> {
        let mut sizes = vec![];
        for i in 0..self.parent.len() {
            if self.parent[i] == i as u32 {
                sizes.push(self.size[i]);
            }
        }
        sizes
    }

    pub fn single_set(&mut self) -> bool {
        let first_parent = self.find_set(0);
        for i in 1..self.parent.len() {
            if self.find_set(i as u32) != first_parent {
                return false;
            }
        }
        return true;
    }
}