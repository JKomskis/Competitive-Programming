#include <bits/stdc++.h>

using namespace std;

int main() {
    string line;
    vector<int> lengths;
    int longest = 0;
    while(getline(cin, line)) {
        lengths.push_back(line.size());
        longest = max(longest, (int)line.size());
    }

    int score = 0;
    for(int i = 0; i < lengths.size()-1; ++i) {
        score += (longest - lengths[i]) * (longest - lengths[i]);
    }
    cout << score;
}