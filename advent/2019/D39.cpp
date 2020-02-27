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

int main() {
    vector<string> grid;
    string line;
    while(getline(cin, line)) {
        grid.push_back(line);
    }

    map<string, point> labeled_points;
    map<point, point> teleports;

    for(int r = 0; r < grid.size()-1; ++r) {
        for(int c = 0; c < grid[0].length()-1; ++c) {
            if(isalpha(grid[r][c]) && isalpha(grid[r+1][c])) {
                point target = {r-1, c};
                if(target.r < 0 || grid[target.r][target.c] != '.') {
                    target = {r+2, c};
                }
                string label = string(1, grid[r][c]) + string(1, grid[r+1][c]);
                if(labeled_points.count(label) == 1) {
                    teleports[target] = labeled_points[label];
                    teleports[labeled_points[label]] = target;
                    labeled_points.erase(label);
                } else {
                    labeled_points[label] = target;
                }
            } else if(isalpha(grid[r][c]) && isalpha(grid[r][c+1])) {
                point target = {r, c-1};
                if(target.c < 0 || grid[target.r][target.c] != '.') {
                    target = {r, c+2};
                }
                string label = string(1, grid[r][c]) + string(1, grid[r][c+1]);
                if(labeled_points.count(label) == 1) {
                    teleports[target] = labeled_points[label];
                    teleports[labeled_points[label]] = target;
                    labeled_points.erase(label);
                } else {
                    labeled_points[label] = target;
                }
            }
        }
    }

    // for(auto p: labeled_points) {
    //     cout << p.first << " " << p.second.r << " " << p.second.c << endl;
    // }

    queue<pair<point, int>> q;
    q.push({labeled_points["AA"], 0});
    vector<vector<bool>> visited(grid.size(), vector<bool>(grid[0].size()));
    int dx[] = {0, 0, -1, 1};
    int dy[] = {-1, 1, 0, 0};
    while(!q.empty()) {
        auto curr = q.front();
        q.pop();

        // cout << curr.first.r << " " << curr.first.c << " " << curr.second << endl;

        if(curr.first == labeled_points["ZZ"]) {
            cout << curr.second << endl;
            break;
        }
        visited[curr.first.r][curr.first.c] = true;
        for(int p = 0; p < 4; ++p) {
            int new_r = curr.first.r + dx[p];
            int new_c = curr.first.c + dy[p];

            if(new_r >= 0 && new_r < grid.size() && new_c >= 0 && new_c < grid[0].size()
                && grid[new_r][new_c] == '.' && !visited[new_r][new_c]) {
                    q.push({{new_r, new_c}, curr.second+1});
                }
        }
        if(teleports.count(curr.first) == 1) {
            point target = teleports[curr.first];
            if(!visited[target.r][target.c]) {
                q.push({target, curr.second+1});
            }
        }
    }
}