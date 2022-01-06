#include <bits/stdc++.h>

using namespace std;

struct UF {
	vector<int> e;
	UF(int n) : e(n, -1) {}
	bool sameSet(int a, int b) { return find(a) == find(b); }
	int size(int x) { return -e[find(x)]; }
	int find(int x) { return e[x] < 0 ? x : e[x] = find(e[x]); }
	bool join(int a, int b) {
		a = find(a), b = find(b);
		if (a == b) return false;
		if (e[a] > e[b]) swap(a, b);
		e[a] += e[b]; e[b] = a;
		return true;
	}
};

int main() {
    int N;
    cin >> N;
    vector<unordered_set<int>> adjList(100001);
    int color[100001];
    for(int i = 0; i < N-1; ++i) {
        int u, v;
        cin >> u >> v;
        adjList[u].insert(v);
        adjList[v].insert(u);
    }

    for(int i = 1; i <= N; ++i) {
        cin >> color[i];
    }

    UF groups(100001);
    for(int i = 1; i <= N; ++i) {
        for(int neighbor: adjList[i]) {
            if(color[i] == color[neighbor]) {
                groups.join(i, neighbor);
            }
        }
    }

    unordered_set<int> numGroups;
    for(int i = 1; i <= N; ++i) {
        numGroups.insert(groups.find(i));
    }
    //cout << "numGroups " << numGroups.size() << endl;

    for(int i = 1; i <= N; ++i) {
        unordered_set<int> groupsCovered;
        groupsCovered.insert(groups.find(i));
        for(int neighbor: adjList[i]) {
            groupsCovered.insert(groups.find(neighbor));
        }

        if(groupsCovered.size() == numGroups.size()) {
            cout << "YES" << endl << i << endl;
            return 0;
        }
    }
    cout << "NO" << endl;
}