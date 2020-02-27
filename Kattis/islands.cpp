#include <bits/stdc++.h>

using namespace std;

int dx[] = {0, 0, -1, 1};
int dy[] = {-1, 1, 0, 0};

int main() {
    int R, C;
    cin >> R >> C;

    char map[50][50];
    for(int r = 0; r < R; ++r) {
        for(int c = 0; c < C; ++c) {
            cin >> map[r][c];
        }
    }

    int ans = 0;
    static bool visited[50][50];
    for(int r = 0; r < R; ++r) {
        for(int c = 0; c < C; ++c) {
            if(visited[r][c] || map[r][c] != 'L') continue;
            ++ans;
            visited[r][c] = true;
            queue<pair<int, int>> q;
            q.push(make_pair(r, c));
            while(!q.empty()) {
                auto curr = q.front();
                q.pop();
                for(int p = 0; p < 4; ++p) {
                    int new_x = curr.first + dx[p];
                    int new_y = curr.second + dy[p];
                    if(new_x >= 0 && new_x < R && new_y >= 0 && new_y < C && !visited[new_x][new_y] && map[new_x][new_y] != 'W') {
                        visited[new_x][new_y] = true;
                        q.push(make_pair(new_x, new_y));
                    }
                }
            }
        }
    }
    
    cout << ans;
}