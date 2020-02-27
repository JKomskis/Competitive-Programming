#include <bits/stdc++.h>

using namespace std;

int main() {
    vector<int> pos;
    string input;
    while(getline(cin, input, ',')) {
        pos.push_back(stoi(input));
    }

    for(int i: pos) {
        cout << i << " ";
    }
    cout << endl;

    pos[1] = 12;
    pos[2] = 2;
    for(int i = 0; i < pos.size(); i += 4) {
        if(pos[i] == 99) break;
        else if(pos[i] == 1) {
            pos[pos[i+3]] = pos[pos[i+1]] + pos[pos[i+2]];
        } else if(pos[i] == 2) {
            pos[pos[i+3]] = pos[pos[i+1]] * pos[pos[i+2]];
        }
    }

    cout << pos[0] << endl;
}