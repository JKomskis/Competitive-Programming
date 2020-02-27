#include <bits/stdc++.h>

using namespace std;

struct point {
    int x, y;
};

int main() {
    vector<point> asteroids;
    string line;
    int y = 0;
    while(cin >> line) {
        for(int x = 0; x < line.length(); ++x) {
            if(line[x] == '#') {
                asteroids.push_back({x, y});
            }
        }
        ++y;
    }

    int ans = 0;
    for(point ast: asteroids) {
        set<double> angles;
        for(point other: asteroids) {
            if(ast.x == other.x && ast.y == other.y) continue;

            int dx = ast.x - other.x;
            int dy = ast.y - other.y;
            double ang = atan2(dy, dx);
            angles.insert(ang);
        }
        ans = max(ans, static_cast<int>(angles.size()));
    }
    cout << ans << endl;
}