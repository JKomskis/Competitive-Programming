#include <bits/stdc++.h>

using namespace std;

struct point {
    int r, c, curr_num, dist;
};

int main() {
    int N, K;
    cin >> N >> K;

    queue<point> q;
    int grid[50][50];
    for(int i = 0; i < N; ++i) {
        for(int j = 0; j < N; ++j) {
            cin >> grid[i][j];
            if(grid[i][j] == 1) {
                q.push({i, j, 1, 0});
            }
        }
    }

    if(N == 1 && K == 1) {
        cout << 0 << endl;
        return 0;
    }

    int dr[] = {-1, 0, 0, 1};
    int dc[] = {0, -1, 1, 0};
    bool visited[50][50][2501];
    while(!q.empty()) {
        point p = q.front();
        q.pop();

        if(visited[p.r][p.c][p.curr_num]) {
            continue;
        }
        visited[p.r][p.c][p.curr_num] = true;
        if(p.curr_num == K+1) {
            cout << p.dist-1 << endl;
            return 0;
        }

        int next_num = grid[p.r][p.c] == p.curr_num ? p.curr_num+1 : p.curr_num;
        for(int d = 0; d < 4; ++d) {
            int new_r = p.r + dr[d];
            int new_c = p.c + dc[d];
            if(new_r >= 0 && new_r < N && new_c >= 0 && new_c < N
                && !visited[new_r][new_c][next_num]) {
                    q.push({new_r, new_c, next_num, p.dist+1});
            }
        }
    }

    cout << -1 << endl;
}