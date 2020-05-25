#include <bits/stdc++.h>

using namespace std;

int R, C;
string grid[100];
int id[100][100];

int dr[] = {-1, -1, -1, 0, 0, 1, 1, 1};
int dc[] = {-1, 0, 1, -1, 1, -1, 0, 1};
void flood(int r, int c, int curr_id) {
    id[r][c] = curr_id;
    for(int p = 0; p < 8; ++p) {
        int new_r = r + dr[p];
        int new_c = c + dc[p];

        if(new_r >= 0 && new_r < R && new_c >= 0 && new_c < C && grid[new_r][new_c] == '#' && id[new_r][new_c] == -1) {
            flood(new_r, new_c, curr_id);
        }
    }
}

int main() {
    cin >> R >> C;
    for(int r = 0; r < R; ++r) {
        cin >> grid[r];
    }

    int ans = 0;
    memset(id, -1, sizeof id);
    for(int r = 0; r < R; ++r) {
        for(int c = 0; c < C; ++c) {
            if(grid[r][c] == '#' && id[r][c] == -1) {
                flood(r, c, ans++);
            }
        }
    }

    // for(int r = 0; r < R; ++r) {
    //     for(int c = 0; c < C; ++c) {
    //         cout << id[r][c] << " ";
    //     }
    //     cout << endl;
    // }
    cout << ans << endl;
}