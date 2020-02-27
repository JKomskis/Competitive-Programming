#include <bits/stdc++.h>

using namespace std;

int main() {
    vector<pair<char, int>> wire1, wire2;
    string str;
    getline(cin, str);
    char c;
    int n;
    // const char *cstr = str.c_str();
    // sscanf(cstr, "%c%d", &c, &n);
    // wire1.push_back(make_pair(c, n));
    // while(sscanf(cstr, ",%c%d", &c, &n) == 1) {
    //     wire1.push_back(make_pair(c, n));
    // }
    stringstream ss(str);
    ss >> c >> n;
    wire1.push_back(make_pair(c, n));
    while(ss >> c >> c >> n) {
        wire1.push_back(make_pair(c, n));
    }

    getline(cin, str);
    ss = stringstream(str);
    ss >> c >> n;
    wire2.push_back(make_pair(c, n));
    while(ss >> c >> c >> n) {
        wire2.push_back(make_pair(c, n));
    }

    map<pair<int, int>, int> wirePoints, intersection;
    pair<int, int> curr = {0, 0};
    int step = 1;
    for(auto p: wire1) {
        if(p.first == 'U') {
            for(int i = 1; i <= p.second; ++i) {
                wirePoints[make_pair(curr.first, curr.second-i)] = step++;
            }
            curr = {curr.first, curr.second-p.second};
        } else if(p.first == 'D') {
            for(int i = 1; i <= p.second; ++i) {
                wirePoints[make_pair(curr.first, curr.second+i)] = step++;
            }
            curr = {curr.first, curr.second+p.second};
        } else if(p.first == 'L') {
            for(int i = 1; i <= p.second; ++i) {
                wirePoints[make_pair(curr.first-i, curr.second)] = step++;
            }
            curr = {curr.first-p.second, curr.second};
        } else if(p.first == 'R') {
            for(int i = 1; i <= p.second; ++i) {
                wirePoints[make_pair(curr.first+i, curr.second)] = step++;
            }
            curr = {curr.first+p.second, curr.second};
        }
    }

    curr = {0, 0};
    step = 1;
    for(auto p: wire2) {
        if(p.first == 'U') {
            for(int i = 1; i <= p.second; ++i) {
                auto point = make_pair(curr.first, curr.second-i);
                if(wirePoints.count(point) == 1) {
                    intersection[point] = step + wirePoints[point];
                }
                ++step;
            }
            curr = {curr.first, curr.second-p.second};
        } else if(p.first == 'D') {
            for(int i = 1; i <= p.second; ++i) {
                auto point = make_pair(curr.first, curr.second+i);
                if(wirePoints.count(point) == 1) {
                    intersection[point] = step + wirePoints[point];
                }
                ++step;
            }
            curr = {curr.first, curr.second+p.second};
        } else if(p.first == 'L') {
            for(int i = 1; i <= p.second; ++i) {
                auto point = make_pair(curr.first-i, curr.second);
                if(wirePoints.count(point) == 1) {
                    intersection[point] = step + wirePoints[point];
                }
                ++step;
            }
            curr = {curr.first-p.second, curr.second};
        } else if(p.first == 'R') {
            for(int i = 1; i <= p.second; ++i) {
                auto point = make_pair(curr.first+i, curr.second);
                if(wirePoints.count(point) == 1) {
                    intersection[point] = step + wirePoints[point];
                }
                ++step;
            }
            curr = {curr.first+p.second, curr.second};
        }
    }

    int ans = 1000000000;
    for(auto p: intersection) {
        ans = min(ans, p.second);
    }
    cout << ans << endl;



    // for(auto p: wire1) {
    //     cout << p.first << " " << p.second << endl;
    // }
}