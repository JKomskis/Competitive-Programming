#include <bits/stdc++.h>

using namespace std;

int main() {
    int N, M;
    cin >> N >> M;

    vector<unordered_set<int>> adj_list(N+1);
    for(int i = 0; i < M; ++i) {
        int a, b;
        cin >> a >> b;
        adj_list[a].insert(b);
        adj_list[b].insert(a);
    }

    vector<int> to_remove;
    for(int i = 1; i <= N; ++i) {
        if(adj_list[i].size() == 1) {
            to_remove.push_back(i);
        }
    }

    int ans = 0;
    while(!to_remove.empty()) {
        vector<int> to_remove_next;
        ++ans;
        for(int student: to_remove) {
            if(adj_list[student].size() != 1) continue;

            int neighbor = *begin(adj_list[student]);
            adj_list[neighbor].erase(student);
            if(adj_list[neighbor].size() == 1) {
                to_remove_next.push_back(neighbor);
            }
        }
        to_remove.clear();
        for(int student: to_remove_next) {
            if(adj_list[student].size() == 1) {
                to_remove.push_back(student);
            }
        }
    }

    cout << ans << endl;
}