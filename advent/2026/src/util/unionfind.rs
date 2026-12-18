pub struct UnionFind {
    parent: Vec<i32>,
    num_components: i32,
}

impl UnionFind {
    pub fn new(n: i32) -> UnionFind {
        let mut parent = vec![0; n as usize];
        for i in 0..n {
            parent[i as usize] = i;
        }
        UnionFind {
            parent,
            num_components: n,
        }
    }

    pub fn find(&mut self, a: i32) -> i32 {
        if self.parent[a as usize] == a {
            return a;
        }

        self.parent[a as usize] = self.find(self.parent[a as usize]);
        self.parent[a as usize]
    }

    pub fn union(&mut self, a: i32, b: i32) {
        let root_a = self.find(a);
        let root_b = self.find(b);

        if root_a != root_b {
            self.parent[root_a as usize] = root_b;
            self.num_components -= 1;
        }
    }

    pub fn num_components(&self) -> i32 {
        self.num_components
    }
}
