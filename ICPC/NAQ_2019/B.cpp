#include <bits/stdc++.h>

using namespace std;

long long gcd(long long a, long long b) {
  return b == 0 ? a : gcd(b, a % b);
}

int main() {
    long long N, M;
    cin >> N >> M;

    long long factor = gcd(N, M);
    long long N_s = N/factor, M_s = M/factor;
    if((N_s % 2 == 1) && (M_s % 2 == 1)) {
        cout << factor << endl;
    } else {
        cout << "0" << endl;
    }
}