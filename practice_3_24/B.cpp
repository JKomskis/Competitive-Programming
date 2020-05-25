#include <bits/stdc++.h>

using namespace std;

string modify(const string &s, int k) {
    if(((s.length() - k + 1) % 2) == 0) {
        return s.substr(k-1).append(s.substr(0, k-1));
    } else {
        return s.substr(k-1).append(rbegin(s)+(s.length()-k+1), rend(s));
    }
}

int main() {
    int T;
    cin >> T;
    while(T-- > 0) {
        int N;
        cin >> N;
        string s;
        cin >> s;

        char start = 'z';
        vector<int> idxs;
        for(int i = 0; i < N; ++i) {
            if(start > s[i]) {
                start = s[i];
                idxs.clear();
                idxs.push_back(i);
            } else if(start == s[i]) {
                idxs.push_back(i);
            }
        }

        string min_s = s;
        int min_idx = 1;
        for(int idx: idxs) {
            string modded = modify(s, idx+1);
            if(modded < min_s) {
                min_s = modded;
                min_idx = idx+1;
            }
        }

        cout << min_s << endl << min_idx << endl;
    }
}