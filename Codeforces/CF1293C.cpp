#include <bits/stdc++.h>

using namespace std;

static int n, q;
static bool maze[2][100000];
static bool blocked_cols[100000];
static int num_blocked_cols = 0;

bool col_blocked(int c) {
    if(maze[0][c] && maze[1][c]) {
        return true;
    }
    if(maze[0][c] && c < n-1 && maze[1][c+1]) {
        return true;
    }
    if(maze[1][c] && c < n-1 && maze[0][c+1]) {
        return true;
    }

    return false;
}

int main() {
    cin >> n >> q;

    memset(maze, false, sizeof maze);
    memset(blocked_cols, false, sizeof blocked_cols);
    for(int i = 0; i < q; ++i) {
        int r, c;
        cin >> r >> c;
        --r; --c;

        maze[r][c] = !maze[r][c];
        if(c > 0) {
            if(blocked_cols[c-1] && !col_blocked(c-1)) {
                blocked_cols[c-1] = false;
                --num_blocked_cols;
            } else if(!blocked_cols[c-1] && col_blocked(c-1)) {
                blocked_cols[c-1] = true;
                ++num_blocked_cols;
            }
        }
        if(blocked_cols[c] && !col_blocked(c)) {
            blocked_cols[c] = false;
            --num_blocked_cols;
        } else if(!blocked_cols[c] && col_blocked(c)) {
            blocked_cols[c] = true;
            ++num_blocked_cols;
        }
        
        cout << (num_blocked_cols == 0 ? "Yes" : "No") << endl;
    }
}