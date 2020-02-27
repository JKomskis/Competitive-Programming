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
    point best_point;
    vector<pair<double, point>> best_angles;
    for(point ast: asteroids) {
        set<double> angles;
        vector<pair<double, point>> all_angles;
        for(point other: asteroids) {
            if(ast.x == other.x && ast.y == other.y) continue;

            int dx = other.x - ast.x;
            int dy = other.y - ast.y;
            double ang = atan2(dy, dx);
            angles.insert(ang);
            all_angles.push_back(make_pair(ang, other));
        }
        if(angles.size() > ans) {
            ans = angles.size();
            best_point = ast;
            best_angles = move(all_angles);
        }
    }

    sort(begin(best_angles), end(best_angles), [&](const auto &a, const auto &b){
        if(a.first != b.first) {
            return a.first < b.first;
        }
        if(a.second.x != b.second.x) {
            return abs(best_point.x-a.second.x) < abs(best_point.x-b.second.x);
        }
        return abs(best_point.y-a.second.y) < abs(best_point.y-b.second.y);
    });
    cout << ans << endl;
    cout << best_point.x << " " << best_point.y << endl;
    for(auto ang: best_angles) {
        cout << ang.first << " (" << ang.second.x << " " << ang.second.y << ")" << ", ";
    }
    cout << endl;
    double start_angle = atan2(-1, 0);
    int curr_idx = 0;
    while(best_angles[curr_idx].first != start_angle) ++curr_idx;

    point last = best_angles[curr_idx].second;
    int ast_num = 0;
    while(ast_num != 200) {
        double prev_ang = best_angles[curr_idx].first;

        last = best_angles[curr_idx].second;
        best_angles.erase(begin(best_angles)+curr_idx);
        while(best_angles[curr_idx].first == prev_ang) curr_idx = (curr_idx+1)%best_angles.size();

        cout << ast_num << " " << last.x << " " << last.y << endl;
        ++ast_num;
    }

    cout << last.x << " " << last.y << " " << last.x*100+last.y << endl;

}