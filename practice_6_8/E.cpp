#include <bits/stdc++.h>

using namespace std;

#define rep(i, a, b) for(int i = a; i < (b); ++i)
#define all(x) begin(x), end(x)
#define sz(x) (int)(x).size()
typedef long long ll;
typedef pair<int, int> pii;
typedef vector<int> vi;

template<class T> T edmondsKarp(vector<unordered_map<int, T>> graph, int source, int sink) {
	assert(source != sink);
	T flow = 0;
	vi par(sz(graph)), q = par;

	for (;;) {
		fill(all(par), -1);
		par[source] = 0;
		int ptr = 1;
		q[0] = source;

		rep(i,0,ptr) {
			int x = q[i];
			for (auto e : graph[x]) {
				if (par[e.first] == -1 && e.second > 0) {
					par[e.first] = x;
					q[ptr++] = e.first;
					if (e.first == sink) goto out;
				}
			}
		}
		return flow;
out:
		T inc = numeric_limits<T>::max();
		for (int y = sink; y != source; y = par[y])
			inc = min(inc, graph[par[y]][y]);

		flow += inc;
		for (int y = sink; y != source; y = par[y]) {
			int p = par[y];
			if ((graph[p][y] -= inc) <= 0) graph[p].erase(y);
			graph[y][p] += inc;
		}
	}
}

struct ice {
    int x, y, penguins, strength;
};

double dist2(int x1, int y1, int x2, int y2) {
    return (x1-x2) * (x1-x2) + (y1-y2) * (y1-y2);
}

int main() {
    int N;
    double D;
    cin >> N >> D;
    double D2 = D*D;

    vector<unordered_map<int, int>> graph(N*2+1);

    ice points[100];
    int totalPenguins = 0;
    for(int i = 0; i < N; ++i) {
        cin >> points[i].x >> points[i].y >> points[i].penguins >> points[i].strength;
        totalPenguins += points[i].penguins;
        // connect source to points
        graph[graph.size()-1][2*i] = points[i].penguins;
    }

    for(int i = 0; i < N; ++i) {
        graph[2*i][2*i+1] = points[i].strength;
    }

    for(int i = 0; i < N; ++i) {
        for(int j = i+1; j < N; ++j) {
            if(dist2(points[i].x, points[i].y, points[j].x, points[j].y) <= D2) {
                // connect points to each other
                graph[2*i+1][2*j] = 0x3f3f3f3f;
                graph[2*j+1][2*i] = 0x3f3f3f3f;
            }
        }
    }

    bool at_least_one = false;
    for(int i = 0; i < N; ++i) {
        int flow = edmondsKarp<int>(graph, N*2, 2*i);
        //cout << "flow " << i << " " << flow << endl;
        if(flow == totalPenguins) {
            cout << i << " ";
            at_least_one = true;
        }
    }
    if(!at_least_one) {
        cout << -1;
    }

}