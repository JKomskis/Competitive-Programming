#include <bits/stdc++.h>

using namespace std;

int id[1001];
int rnk[1001];

int find(int i) {
    while(i != id[i]) {
        id[i] = id[id[i]];
        i = id[i];
    }
    return i;
}

void unite(int p, int q) {
    int i = find(p);
    int j = find(q);
    if(i == j) return;

    if(rnk[i] < rnk[j]) {
        id[i] = j;
    } else if(rnk[i] > rnk[j]) {
        id[j] = i;
    } else {
        id[j] = i;
        ++rnk[i];
    }
}

struct edge {
    int src, dest, weight;
};

int main() {
    int T, P, N, M;
    cin >> T;
    while(T-- > 0) {
        for(int i = 0; i < 1001; ++i) {
            id[i] = i;
            rnk[i] = 0;
        }

        cin >> P >> N >> M;
        vector<edge> edges(M);
        for(int i = 0; i < M; ++i) {
            cin >> edges[i].src >> edges[i].dest >> edges[i].weight;
        }

        sort(begin(edges), end(edges), [](const edge &a, const edge &b) {
            return a.weight < b.weight;
        });
        int sum = 0;
        for(int i = 0; i < M; ++i) {
            if(find(edges[i].src) != find(edges[i].dest)) {
                sum += edges[i].weight;
            }
            unite(edges[i].src, edges[i].dest);
        }

        cout << sum*P << endl;
    }
}