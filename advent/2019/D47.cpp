#include <bits/stdc++.h>

using namespace std;

int main() {
    vector<vector<char>> grid(5, vector<char>(5));
    for(int r = 0; r < 5; ++r) {
        for(int c = 0; c < 5; ++c) {
            cin >> grid[r][c];
        }
    }

    set<vector<vector<char>>> previous;
    int dx[] = {0, 0, -1, 1};
    int dy[] = {-1, 1, 0, 0};
    while(true) {
        for(int r = 0; r < 5; ++r) {
            for(int c = 0; c < 5; ++c) {
                cout << grid[r][c];
            }
            cout << endl;
        }
        cout << endl;
        if(previous.count(grid) == 1) {
            break;
        }
        previous.insert(grid);
        
        vector<vector<char>> new_grid(5, vector<char>(5, '.'));
        for(int r = 0; r < 5; ++r) {
            for(int c = 0; c < 5; ++c) {
                int bugs = 0;
                for(int p = 0; p < 4; ++p) {
                    int new_r = r + dx[p];
                    int new_c = c + dy[p];
                    if(new_r >= 0 && new_r < 5 && new_c >= 0 && new_c < 5 && grid[new_r][new_c] == '#') {
                        ++bugs;
                    }
                }

                // cout << r << " " << c << " " << grid[r][c] << " " << bugs << endl;
                if(grid[r][c] == '#' && bugs == 1) {
                    new_grid[r][c] = '#';
                } else if(grid[r][c] == '.' && (bugs == 1 || bugs == 2)) {
                    new_grid[r][c] = '#';
                }
            }
        }
        grid = new_grid;
    }

    int ans = 0;
    int val = 1;
    for(int r = 0; r < 5; ++r) {
        for(int c = 0; c < 5; ++c) {
            if(grid[r][c] == '#') {
                ans += val;
            }
            val *= 2;
        }
    }

    cout << ans << endl;
}