#include <bits/stdc++.h>
#define EPS 0.000000001

using namespace std;

double f_prime(double x, double g, double h, double w) {
    return x / sqrt(g*g + x*x) + (x-w) / sqrt(h*h + (w-x)*(w-x));
}

double bin_search(double g, double h, double w) {
    double lo = 0;
    double hi = w;
    while (hi - lo > EPS) {
        double mid = (hi+lo)/2;
        //cout << lo << " " << mid << " " << hi << endl;

        double der = f_prime(mid, g, h, w);
        if(der < 0) {
            lo = mid;
        } else {
            hi = mid;
        }
    }

    return lo;
}

int main() {
    int cc = 0;
    cin >> cc;
    while(cc-- > 0) {
        double w, g, h, r;

        cin >> w >> g >> h >> r;
        g -= r;
        h -= r;

        double x = bin_search(g, h, w);

        double min = sqrt(w*w + abs(g-h)*abs(g-h));
        double max = sqrt(g*g + x*x) + sqrt(h*h + (w-x)*(w-x));

        printf("%.8f %.8f\n", min, max);
    }
}

// int main() {
//     int cc = 0;
//     cin >> cc;
//     while(cc-- > 0) {
//         double w, g, h, r;

//         cin >> w >> g >> h >> r;
//         g -= r;
//         h -= r;

//         double min = sqrt(w*w + abs(g-h)*abs(g-h));

//         double boundary = g / (g+h) * w;
//         double max;
//         if(g == 0 && h == 0) {
//             max = min;
//         } else {
//             max = sqrt( (boundary*boundary) + g*g ) + sqrt( (w-boundary)*(w-boundary) + h*h );
//         }
//         printf("%.8f %.8f\n", min, max);
//     }
// }