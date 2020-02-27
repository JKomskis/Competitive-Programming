#include <bits/stdc++.h>

using namespace std;
vector<string> grid;
vector<pair<int, int>> key_locs;

vector<pair<char, int>> bfs(int curr_r, int curr_c, int keys) {

    vector<vector<bool>> visited(grid.size(), vector<bool>(grid[0].size()));
    queue<tuple<int, int, int>> q;
    q.push({curr_r, curr_c, 0});
    vector<pair<char, int>> reachable_keys;

    int dr[] = {0, 0, -1, 1};
    int dc[] = {-1, 1, 0, 0};
    while(!q.empty()) {
        auto loc = q.front();
        q.pop();

        visited[get<0>(loc)][get<1>(loc)] = true;
        if(grid[get<0>(loc)][get<1>(loc)] - 'a' >= 0 && grid[get<0>(loc)][get<1>(loc)] - 'a' < 26
            && (keys & (1<<grid[get<0>(loc)][get<1>(loc)] - 'a')) == 0) {
            reachable_keys.push_back({grid[get<0>(loc)][get<1>(loc)], get<2>(loc)});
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

                    q.push({new_r, new_c, get<2>(loc)+1});
                }
        }
    }

    return reachable_keys;
}

map<tuple<int, int, int>, int> memo;
int solve(int curr_r, int curr_c, int keys) {
    // cout << "solve " << curr_r << " " << curr_c << " " << keys << endl;
    if(keys == (1<<(key_locs.size())) - 1) return 0;
    if(memo.count(make_tuple(curr_r, curr_c, keys)) == 1) {
        return memo[make_tuple(curr_r, curr_c, keys)];
    }
    auto reachable = bfs(curr_r, curr_c, keys);
    // cout << "reachable: ";
    // for(auto pair: reachable) {
    //     cout << "(" << pair.first << ", " << pair.second << ") ";
    // }
    // cout << endl;

    int steps = 0x3f3f3f3f;
    for(auto pair: reachable) {
        int key_num = pair.first - 'a';
        if((keys & (1<<key_num)) != 0) continue;
        steps = min(steps, solve(key_locs[key_num].first, key_locs[key_num].second, (keys | (1<<key_num))) + pair.second);
    }
    return memo[make_tuple(curr_r, curr_c, keys)] = steps;
}

int main() {
    string line;
    while(cin >> line) {
        grid.push_back(line);
    }
    int max_key = 0;
    key_locs.resize(26);

    int curr_r, curr_c;
    for(int r = 0; r < grid.size(); ++r) {
        for(int c = 0; c < grid[0].size(); ++c) {
            if(grid[r][c] == '@') {
                grid[r][c] = '.';
                curr_r = r;
                curr_c = c;
            } else if(grid[r][c] - 'a' >= 0 && grid[r][c] - 'a' < 26) {
                key_locs[grid[r][c] - 'a'].first = r;
                key_locs[grid[r][c] - 'a'].second = c;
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

    cout << solve(curr_r, curr_c, 0) << endl;
}