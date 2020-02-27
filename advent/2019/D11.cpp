#include <bits/stdc++.h>

using namespace std;

int main() {
    unordered_map<string, string> parents;

    string parent, child;
    while(cin >> parent >> child) {
        parents[child] = parent;
    }

    int ans = 0;
    for(auto entry: parents) {
        string curr = entry.first;
        while(parents.count(curr) == 1) {
            ++ans;
            curr = parents[curr];
        }
    }

    cout << ans << endl;
}