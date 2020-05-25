#include <bits/stdc++.h>

using namespace std;

int main() {
    int N;
    cin >> N;
    vector<unordered_set<int>> adj_list(N+1);
    for(int i = 2; i <= N; ++i) {
        int parent;
        cin >> parent;
        adj_list[parent].insert(i);
    }

    bool spruce = true;
    queue<int> q;
    q.push(1);
    while(!q.empty()) {
        int curr = q.front();
        q.pop();

        int num_leaves = 0;
        for(auto child: adj_list[curr]) {
            if(adj_list[child].empty()) {
                ++num_leaves;
            } else {
                q.push(child);
            }
        }
        if(num_leaves < 3) {
            spruce = false;
            break;
        }
    }

    cout << (spruce ? "Yes" : "No") << endl;
}