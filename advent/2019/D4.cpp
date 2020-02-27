#include <bits/stdc++.h>

using namespace std;

int main() {
    vector<int> pos_orig;
    string input;
    while(getline(cin, input, ',')) {
        pos_orig.push_back(stoi(input));
    }

    for(int i: pos_orig) {
        cout << i << " ";
    }
    cout << endl;

    for(int i = 0; i < 99; ++i) {
        for(int j = 0; j < 99; ++j) {
            auto pos = pos_orig;
            pos[1] = i;
            pos[2] = j;
            for(int i = 0; i < pos.size(); i += 4) {
                if(pos[i] == 99) break;
                else if(pos[i] == 1) {
                    pos[pos[i+3]] = pos[pos[i+1]] + pos[pos[i+2]];
                } else if(pos[i] == 2) {
                    pos[pos[i+3]] = pos[pos[i+1]] * pos[pos[i+2]];
                }
            }
            if(pos[0] == 19690720) {
                cout << 100 * i + j << endl;
                return 0;
            }
        }
    }
}