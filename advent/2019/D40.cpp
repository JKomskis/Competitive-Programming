#include <bits/stdc++.h>

using namespace std;

struct point {
    int r, c;
};

bool operator==(const point &lhs, const point &rhs) {
    return tie(lhs.r, lhs.c) == tie(rhs.r, rhs.c);
}

bool operator<(const point &lhs, const point &rhs) {
    return tie(lhs.r, lhs.c) < tie(rhs.r, rhs.c);
}

struct state {
    point p;
    int level, steps;
};

int main() {
    vector<string> grid;
    string line;
    while(getline(cin, line)) {
        grid.push_back(line);
    }

    map<string, point> outer_labels;
    map<point, string> rev_outer_labels;
    map<string, point> inner_labels;
    map<point, string> rev_inner_labels;

    for(int r = 0; r < grid.size()-1; ++r) {
        for(int c = 0; c < grid[0].size()-1; ++c) {
            if(isalpha(grid[r][c]) && isalpha(grid[r+1][c])) {
                string label = "";
                label += grid[r][c];
                label += grid[r+1][c];
                point target;
                if(r > 0 && grid[r-1][c] == '.') {
                    target = {r-1, c};
                } else {
                    target = {r+2, c};
                }

                if(r == 0 || r == grid.size()-2) {
                    outer_labels[label] = target;
                    rev_outer_labels[target] = label;
                } else {
                    inner_labels[label] = target;
                    rev_inner_labels[target] = label;
                }
            } else if(isalpha(grid[r][c]) && isalpha(grid[r][c+1])) {
                string label = "";
                label += grid[r][c];
                label += grid[r][c+1];
                point target;
                if(c > 0 && grid[r][c-1] == '.') {
                    target = {r, c-1};
                } else {
                    target = {r, c+2};
                }

                if(c == 0 || c == grid[0].size()-2) {
                    outer_labels[label] = target;
                    rev_outer_labels[target] = label;
                } else {
                    inner_labels[label] = target;
                    rev_inner_labels[target] = label;
                }
            }
        }
    }

    queue<state> q;
    q.push({outer_labels["AA"], 0, 0});
    int dr[] = {0, 0, -1, 1};
    int dc[] = {-1, 1, 0, 0};
    vector<vector<vector<bool>>> visited(grid.size(), vector<vector<bool>>(grid[0].size(), vector<bool>(64, false)));
    while(!q.empty()) {
        state curr = q.front();
        q.pop();

        if(curr.p == outer_labels["ZZ"] && curr.level == 0) {
            cout << curr.steps << endl;
        }

        for(int p = 0; p < 4; ++p) {
            int new_r = curr.p.r + dr[p];
            int new_c = curr.p.c + dc[p];

            if(new_r >= 0 && new_r < grid.size() && new_c >= 0 && new_c < grid[0].size()
                && grid[new_r][new_c] == '.' && !visited[new_r][new_c][curr.level]) {
                    visited[new_r][new_c][curr.level] = true;
                    q.push({{new_r, new_c}, curr.level, curr.steps+1});
                }
            
            if(rev_outer_labels.count(curr.p) == 1 && curr.level > 0) {
                point target = inner_labels[rev_outer_labels[curr.p]];
                if(!visited[target.r][target.c][curr.level-1]) {
                    visited[target.r][target.c][curr.level-1] = true;
                    q.push({target, curr.level-1, curr.steps+1});
                }
            } else if(rev_inner_labels.count(curr.p) == 1 && curr.level < 64) {
                point target = outer_labels[rev_inner_labels[curr.p]];
                if(!visited[target.r][target.c][curr.level+1]) {
                    visited[target.r][target.c][curr.level+1] = true;
                    q.push({target, curr.level+1, curr.steps+1});
                }
            }
        }
    }
}