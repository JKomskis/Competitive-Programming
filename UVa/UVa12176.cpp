#include <bits/stdc++.h>

using namespace std;

struct road {
    int src, dest, len;
};

struct UF {
	vector<int> e;
	UF(int n) : e(n, -1) {}
	bool same_set(int a, int b) { return find(a) == find(b); }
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

int dfs(int src, int dest, vector<bool> &visited, vector<unordered_map<int, int>> &adj_list) {
    if(src == dest) {
        return 0;
    }

    for(auto entry: adj_list[src]) {
        if(!visited[entry.first]) {
            visited[entry.first] = true;
            int opt = dfs(entry.first, dest, visited, adj_list);
            if(opt != -1) {
                return max(opt, entry.second);
            }
        }
    }
    return -1;
}

int main() {
    int cases;
    cin >> cases;
    for(int cc = 1; cc <= cases; ++cc) {
        int N, R;
        cin >> N >> R;
        vector<road> roads(R);
        for(int i = 0; i < R; ++i) {
            cin >> roads[i].src >> roads[i].dest >> roads[i].len;
        }
        sort(begin(roads), end(roads), [](const road a, const road b){
            return a.len < b.len;
        });

        UF sets(N+1);
        vector<road> mst;
        for(const road r: roads) {
            if(!sets.same_set(r.src, r.dest)) {
                mst.push_back(r);
                sets.join(r.src, r.dest);
            }
        }
        
        vector<unordered_map<int, int>> adj_list(N+1);
        for(const road r: mst) {
            adj_list[r.src][r.dest] = r.len;
            adj_list[r.dest][r.src] = r.len;
        }

        cout << "Case " << cc << endl;
        int Q;
        cin >> Q;
        for(int i = 0; i < Q; ++i) {
            int src, dest;
            cin >> src >> dest;
            vector<bool> visited(N+1, false);
            visited[src] = true;
            cout << dfs(src, dest, visited, adj_list) << endl;
        }
        cout << endl;
    }
}