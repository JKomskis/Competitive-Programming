#include <bits/stdc++.h>

using namespace std;

struct point {
    int r, c;
};
vector<string> grid;
vector<point> key_locs;

vector<tuple<char, int, int>> bfs(vector<point> robots, int keys) {

    vector<vector<bool>> visited(grid.size(), vector<bool>(grid[0].size()));
    queue<tuple<int, int, int, int>> q;
    q.push({robots[0].r, robots[0].c, 0, 0});
    q.push({robots[1].r, robots[1].c, 0, 1});
    q.push({robots[2].r, robots[2].c, 0, 2});
    q.push({robots[3].r, robots[3].c, 0, 3});
    vector<tuple<char, int, int>> reachable_keys;

    int dr[] = {0, 0, -1, 1};
    int dc[] = {-1, 1, 0, 0};
    while(!q.empty()) {
        auto loc = q.front();
        q.pop();

        visited[get<0>(loc)][get<1>(loc)] = true;
        if(grid[get<0>(loc)][get<1>(loc)] - 'a' >= 0 && grid[get<0>(loc)][get<1>(loc)] - 'a' < 26
            && (keys & (1<<grid[get<0>(loc)][get<1>(loc)] - 'a')) == 0) {
            reachable_keys.push_back({grid[get<0>(loc)][get<1>(loc)], get<2>(loc), get<3>(loc)});
        }

        for(int p = 0; p < 4; ++p) {
            int new_r = get<0>(loc) + dr[p];
            int new_c = get<1>(loc) + dc[p];

            if(new_r >= 0 && new_r < grid.size() && new_c >= 0 && new_c < grid[0].size()
                && grid[new_r][new_c] != '#' && !visited[new_r][new_c]) {
                    if(grid[new_r][new_c] - 'A' >= 0 &&grid[new_r][new_c] - 'A' < 26) {
                        int key_needed = grid[new_r][new_c] - 'A';
                        //cout << grid[new_r][new_c] << " " << key_needed << " " << keys << " " << (keys & (1<<key_needed)) << endl;
                        if((keys & (1<<key_needed)) == 0) {
                            continue;
                        }
                    }

                    q.push({new_r, new_c, get<2>(loc)+1, get<3>(loc)});
                }
        }
    }

    return reachable_keys;
}

tuple<int, int, int, int, int, int, int, int, int> to_tuple(vector<point> vec, int keys) {
    return make_tuple(vec[0].r, vec[0].c, vec[1].r, vec[1].c, vec[2].r, vec[2].c, vec[3].r, vec[3].c, keys);
}

map<tuple<int, int, int, int, int, int, int, int, int>, int> memo;
int solve(vector<point> robots, int keys) {
    // cout << "solve " << curr_r << " " << curr_c << " " << keys << endl;
    if(keys == (1<<(key_locs.size())) - 1) return 0;
    if(memo.count(to_tuple(robots, keys)) == 1) {
        return memo[to_tuple(robots, keys)];
    }
    auto reachable = bfs(robots, keys);
    // cout << "reachable: ";
    // for(auto pair: reachable) {
    //     cout << "(" << pair.first << ", " << pair.second << ") ";
    // }
    // cout << endl;

    int steps = 0x3f3f3f3f;
    for(auto tup: reachable) {
        int key_num = get<0>(tup) - 'a';
        if((keys & (1<<key_num)) != 0) continue;
        auto robots_cp = robots;
        robots_cp[get<2>(tup)].r = key_locs[key_num].r;
        robots_cp[get<2>(tup)].c = key_locs[key_num].c;
        steps = min(steps, solve(robots_cp, (keys | (1<<key_num))) + get<1>(tup));
    }
    return memo[to_tuple(robots, keys)] = steps;
}

int main() {
    string line;
    while(cin >> line) {
        grid.push_back(line);
    }
    int max_key = 0;
    key_locs.resize(26);

    vector<point> robots;
    for(int r = 0; r < grid.size(); ++r) {
        for(int c = 0; c < grid[0].size(); ++c) {
            if(grid[r][c] == '@') {
                grid[r][c] = '.';
                robots.push_back({r, c});
            } else if(grid[r][c] - 'a' >= 0 && grid[r][c] - 'a' < 26) {
                key_locs[grid[r][c] - 'a'].r = r;
                key_locs[grid[r][c] - 'a'].c = c;
                max_key = max(max_key, grid[r][c]-'a');
            }
        }
    }
    key_locs.resize(max_key+1);

    // cout << "key_locs ";
    // for(auto pair: key_locs) {
    //     cout << "(" << pair.first << ", " << pair.second << ") ";
    // }
    // cout << endl;

    cout << solve(robots, 0) << endl;
}