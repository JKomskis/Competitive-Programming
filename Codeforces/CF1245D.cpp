#include <bits/stdc++.h>

using namespace std;

struct city {
    int x, y, station_cost, wire_cost;
};

int main() {
    int N;
    city cities[2000];
    for(int i = 0; i < N; ++i) {
        cin >> cities[i].x >> cities[i].y;
    }
    for(int i = 0; i < N; ++i) {
        cin >> cities[i].station_cost;
    }
    for(int i = 0; i < N; ++i) {
        cin >> cities[i].wire_cost;
    }
    sort(begin(cities), end(cities), [](const city &a, const city &b) {
        return a.station_cost < b.station_cost;
    });

    for(int i = 0; i < N; ++i) {
        
        for(int j = 0; j < N; ++j) {

        }
    }
}