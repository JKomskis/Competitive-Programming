#include <bits/stdc++.h>

using namespace std;

vector<int> out;
unordered_map<int, int> memo;

int solve(int idx, int h) {
    // cout << "h " << h << endl;
    if(memo.find(h) != end(memo)) return memo[h];
    if(idx == out.size()-1) return 0;

    int opt1 = solve(idx+1, out[idx+1]) + 1;
    bool free = (idx < out.size()-2 && out[idx+1]-out[idx+2]==1)
                || (idx == out.size()-2);
    int opt2 = solve(idx+1, out[idx+1]-1) + ( free ? 0 : 1);
    // cout << "opt1 " << opt1 << " opt2 " << opt2 << endl;
    return memo[h] = min(opt1, opt2);
}

int main() {
    int Q;
    cin >> Q;
    while(Q-- > 0) {
        int H, N;
        cin >> H >> N;
        memo.clear();
        out.clear();
        memo[0] = 0; memo[1] = 0; memo[2] = 0;
        for(int i = 0; i < N; ++i) {
            int h;
            cin >> h;
            out.push_back(h);
        }

        // for(int i: out) {
        //     cout << i << " ";
        // }
        // cout << endl;

        cout << solve(0, out[0]) << endl;
    }
}