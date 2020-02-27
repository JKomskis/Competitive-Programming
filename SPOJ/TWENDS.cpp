#include <bits/stdc++.h>

using namespace std;

int cards[1000];
int n;

int memo[1000][1000];
int solve(int left, int right) {
    if(right - left == 1) return max(cards[left], cards[right]);
    if(memo[left][right] != -1) return memo[left][right];

    int ans = 0;
    if(cards[left+1] >= cards[right]) {
        ans = solve(left+2, right) + cards[left];
    } else {
        ans = solve(left+1, right-1) + cards[left];
    }
    if(cards[left] >= cards[right-1]) {
        ans = max(ans, solve(left+1, right-1) + cards[right]);
    } else {
        ans = max(ans, solve(left, right-2) + cards[right]);
    }
    return memo[left][right] = ans;
}

int main() {
    int game = 1;
    while(true) {
        cin >> n;

        if(n == 0) break;

        int total = 0;
        for(int i = 0; i < n; ++i) {
            cin >> cards[i];
            total += cards[i];
        }

        memset(memo, -1, sizeof memo);
        int p1 = solve(0, n-1);
        cout << "In game " << game << ", the greedy strategy might lose by as many as " << p1-(total-p1) << " points." << endl;
        ++game;
    }
}