#include <bits/stdc++.h>

using namespace std;

long long memo[100001][5];
int points[] = {2, 3, 6, 7, 8};
long long solve(int S, int idx) {
    if(S < 0) return 0;
    if(memo[S][idx] != -1) return memo[S][idx];

    long long count = 0;
    for(int i = idx; i < 5; ++i) {
        count += solve(S-points[i], i);
    }
    return memo[S][idx] = count;
}

long long dp[100001];
void bottomup() {
    dp[0] = 1;
    for(int i = 0; i < 5; ++i) {
        for(int j = points[i]; j < 100001; ++j) {
            dp[j] += dp[j-points[i]];
        }
    }
}

int main() {
    int N;
    cin >> N;
    memset(memo, -1, sizeof memo);
    for(int i = 0; i < 5; ++i)
        memo[0][i] = 1;

    bottomup();
    for(int i = 0; i < N; ++i) {
        int S;
        cin >> S;
        //cout << solve(S, 0) << endl;
        cout << dp[S] << endl;
    }
}