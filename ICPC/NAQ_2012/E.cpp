#include <bits/stdc++.h>

using namespace std;

double eval(double a0, double a1, double a2, double a3, double x) {
    return a0 + a1*x + a2*x*x + a3*x*x*x;
}

int main() {
    while(cin) {
        double b0, b1, b2, b3, t0, t1, t2, t3;
        cin >> b0 >> b1 >> b2 >> b3 >> t0 >> t1 >> t2 >> t3;
        string line;
        getline(cin, line);
        double min_dist = 10000000000, max_dist = -10000000000;
        for(double i = 0; i <= 1; i += 0.0000001) {
            double dist = eval(t0, t1, t2, t3, i) - eval(b0, b1, b2, b3, i);
            min_dist = min(min_dist, dist);
            max_dist = max(max_dist, dist);
        }
        cout << max_dist - min_dist << endl;
    }
}