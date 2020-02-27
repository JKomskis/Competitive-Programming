#include <bits/stdc++.h>

using namespace std;

int main() {
    vector<set<int>> char_pos(26, set<int>());
    string input;
    cin >> input;
    for(int i = 0; i < input.length(); ++i) {
        char_pos[input[i]-'a'].insert(i);
    }

    int Q;
    cin >> Q;
    for(int i = 0; i < Q; ++i) {
        int type;
        cin >> type;
        if(type == 1) {
            int pos;
            char new_letter;
            cin >> pos >> new_letter;
            --pos;
            char_pos[input[pos]-'a'].erase(pos);
            char_pos[new_letter-'a'].insert(pos);
            input[pos] = new_letter;
        } else {
            int l, r;
            cin >> l >> r;
            --l; --r;
            int unique = 0;
            for(int j = 0; j < 26; ++j) {
                auto &s = char_pos[j];
                auto it = s.upper_bound(l-1);
                if(it != s.end() && *it <= r) {
                    //cout << (char)(i+'a') << " " << *it << " " << r << endl;
                    ++unique;
                }
            }
            cout << unique << "\n";
        }
    }
}