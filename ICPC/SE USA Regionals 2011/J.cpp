#include <bits/stdc++.h>

using namespace std;

bool check_digits(int X, int f, int f2) {
    int X_d[10];
    memset(X_d, 0, sizeof(X_d[0]) * 10);
    int f_d[10];
    memset(f_d, 0, sizeof(f_d[0]) * 10);
    while(X != 0) {
        ++X_d[X%10];
        X /= 10;
    }
    while(f != 0) {
        ++f_d[f%10];
        f /= 10;
    }
    while(f2 != 0) {
        ++f_d[f2%10];
        f2 /= 10;
    }

    for(int i = 0; i < 10; ++i) {
        //cout << "X " << X << " i " << i << " " << X_d[i] << " " << f_d[i] << endl; 
        if(X_d[i] != f_d[i]) return false;
    }
    return true;
}

int main() {
    int X;
    cin >> X;
    while(X != 0) {
        //cout << "X " << X << endl;
        bool isVampire = false;
        while(!isVampire) {
            //cout << "X " << X << endl;
            int sqrt_x = sqrt(X);
            for(int f = 2; f <= sqrt_x+1; ++f) {
                if(X % f == 0) {
                    isVampire |= check_digits(X, f, X/f);
                }
                if(isVampire) {
                    cout << X << "\n";
                    break;
                }
            }
            ++X;
        }

        cin >> X;
    }
}