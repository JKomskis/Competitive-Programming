#include <bits/stdc++.h>

using namespace std;
int main() {
    int t, b, p, f, h, c;

    cin >> t;
    while(t-- > 0) {
        cin >> b >> p >> f >> h >> c;

        int profit = 0;
        int sandwiches = b / 2;
        if(c > h) {
            if(sandwiches >= f) {
                profit += c * f;
                sandwiches -= f;
            } else {
                profit += c * sandwiches;
                sandwiches = 0;
            }

            if(sandwiches >= p) {
                profit += h * p;
            } else {
                profit += h * sandwiches;
            }
        } else {
            if(sandwiches >= p) {
                profit += h * p;
                sandwiches -= p;
            } else {
                profit += h * sandwiches;
                sandwiches = 0;
            }

            if(sandwiches >= f) {
                profit += c * f;
            } else {
                profit += c * sandwiches;
            }
        }
        
        cout << profit << "\n";
    }
}