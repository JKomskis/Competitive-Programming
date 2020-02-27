#include <bits/stdc++.h>

using namespace std;

int main() {
    int N, K;
    cin >> N >> K;
    deque<int> q;
    set<int> contains;
    for(int i = 0; i < N; ++i) {
        int id;
        cin >> id;
        if(contains.count(id) == 0) {
            if(contains.size() == K) {
                int to_remove = q.front();
                q.pop_front();
                contains.erase(to_remove);
            }

            q.push_back(id);
            contains.insert(id);
        }
    }

    cout << contains.size() << endl;
    while(!q.empty()) {
        cout << q.back() << " ";
        q.pop_back();
    }
    cout << endl;
}