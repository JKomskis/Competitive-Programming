#include <bits/stdc++.h>

using namespace std;

int main() {
    int T;
    cin >> T;
    while(T-- > 0) {
        int H, W;
        cin >> H >> W;
        int grid[100][100];
        for(int r = 0; r < H; ++r) {
            for(int c = 0; c < W; ++c) {
                cin >> grid[r][c];
            }
        }

        int dp[100][100];
        memset(dp, 0, sizeof dp);
        for(int c = 0; c < W; ++c) {
            dp[0][c] = grid[0][c];
        }
        for(int r = 1; r < H; ++r) {
            for(int c = 0; c < W; ++c) {
                dp[r][c] = dp[r-1][c];
                if(c != 0) {
                    dp[r][c] = max(dp[r][c], dp[r-1][c-1]);
                }
                if(c != W-1) {
                    dp[r][c] = max(dp[r][c], dp[r-1][c+1]);
                }
                dp[r][c] += grid[r][c];
            }
        }
        int ans = 0;
        for(int c = 0; c < W; ++c) {
            ans = max(ans, dp[H-1][c]);
        }
        cout << ans << endl;
    }
}