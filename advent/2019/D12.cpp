#include <bits/stdc++.h>

using namespace std;

int main() {
    unordered_map<string, string> parents;

    string parent, child, start, end;
    while(cin >> parent >> child) {
        parents[child] = parent;
        if(child == "YOU") {
            start = parent;
        } else if(child == "SAN") {
            end = parent;
        }
    }

    vector<string> start_parents;
    string curr = start;
    while(parents.count(curr) == 1) {
        start_parents.push_back(curr);
        curr = parents[curr];
    }
    start_parents.push_back(parents[curr]);

    vector<string> end_parents;
    curr = end;
    while(parents.count(curr) == 1) {
        end_parents.push_back(curr);
        curr = parents[curr];
    }
    end_parents.push_back(parents[curr]);

    int ans = 1000000000;
    for(int i = 0; i < start_parents.size(); ++i) {
        string inter = start_parents[i];
        cout << "i " << i << " " << inter << endl;
        auto iter = find(end_parents.begin(), end_parents.end(), inter);
        if(iter != end_parents.end()) {
            cout << *iter << " " << iter-end_parents.begin() << endl;
            ans = min(ans, static_cast<int>(i + (iter-end_parents.begin())));
        }
    }

    cout << ans << endl;
}