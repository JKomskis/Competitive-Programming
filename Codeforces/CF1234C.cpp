#include <bits/stdc++.h>

using namespace std;

int main() {
    int Q;
    cin >> Q;
    bool is_curve[2][200000];
    while(Q-- > 0) {
        int N;
        cin >> N;
        for(int r = 0; r < 2; ++r) {
            for(int c = 0; c < N; ++c) {
                char type;
                cin >> type;
                is_curve[r][c] = type >= '3';
            }
        }

        bool water_first_row = true;
        bool possible = true;
        for(int c = 0; c < N; ++c) {
            //cout << "water: " << water_first_row << " c " << c << endl;
            if(water_first_row && is_curve[0][c]) {
                if(!is_curve[1][c]) {
                    possible = false;
                    break;
                }
                water_first_row = !water_first_row;
            } else if(!water_first_row && is_curve[1][c]) {
                if(!is_curve[0][c]) {
                    possible = false;
                    break;
                }
                water_first_row = !water_first_row;
            }
        }

        if(possible && !water_first_row) {
            cout << "YES" << endl;
        } else {
            cout << "NO" << endl;
        }
    }
}