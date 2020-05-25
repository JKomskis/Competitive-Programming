#include <bits/stdc++.h>

using namespace std;

struct light {
    int d, r, g;
};

int main() {
    int N, L;
    cin >> N >> L;
    light lights[100];
    for(int i = 0; i < N; ++i) {
        cin >> lights[i].d >> lights[i].r >> lights[i].g;
    }
    
    int time = 0;
    int pos = 0;
    for(int i = 0; i < N; ++i) {
        time += lights[i].d - pos;
        int cycle_time = lights[i].r + lights[i].g;
        int mod_time = time % cycle_time;
        if(mod_time < lights[i].r) {
            time += lights[i].r - mod_time;
        }
        pos = lights[i].d;
    }
    time += L - pos;
    cout << time << endl;
}