#include <bits/stdc++.h>

using namespace std;

struct shape {
    string type;
    int x1, y1, x2, y2;
    int x, y, r;
};

int main() {
    int M;
    cin >> M;
    vector<shape> targets;
    for(int i = 0; i < M; ++i) {
        shape s;
        cin >> s.type;
        if(s.type == "rectangle") {
            cin >> s.x1 >> s.y1 >> s.x2 >> s.y2;
        } else {
            cin >> s.x >> s.y >> s.r;
        }
        targets.push_back(s);
    }
    int N;
    cin >> N;
        for(int i = 0; i < N; ++i) {
            int x, y;
            cin >> x >> y;
            int counter = 0;
            for(shape s: targets) {
                if(s.type == "rectangle") {
                    if(x >= s.x1 && x <= s.x2 && y >= s.y1 && y <= s.y2) {
                        counter++;
                    }
                } else {
                    if(((x-s.x) * (x-s.x) + (y-s.y) * (y-s.y)) <= s.r*s.r) {
                        counter++;
                    }
                }
            }
            cout << counter << endl;
        }
}