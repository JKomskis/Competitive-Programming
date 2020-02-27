#include <bits/stdc++.h>

using namespace std;

int main() {
    string line;
    cin >> line;
    int ans = 0;
    bool seen[26];
    for(int i = 0; i < line.length(); ++i) {
        memset(seen, false, sizeof seen);
        for(int j = i+1; j < line.length(); ++j) {
            if(line[i] == line[j]) break;
            if(!seen[line[j] - 'a']) {
                ++ans;
                seen[line[j] - 'a'] = true;
            }
        }
    }
    cout << ans;
}

/*static int next_idx[26][100000];

int main() {
    string str;
    cin >> str;

    for(char c = 'a'; c <= 'z'; ++c) {
        int curr_idx = 200000;
        for(int i = str.length()-1; i >= 0; --i) {
            next_idx[c-'a'][i] = curr_idx;
            if(str[i] == c) {
                curr_idx = i;
            }
        }
    }

    int ans = 0;
    for(int col = 0; col < str.length(); ++col) {
        for(char c = 'a'; c <= 'z'; ++c) {
            //cout << col << " " << c << endl;
            if(str[col] == c) {
                continue;
            }
            if(next_idx[c-'a'][col] < next_idx[str[col]-'a'][col]) {
                ++ans;
            }
        }
    }

    cout << ans << endl;
}*/