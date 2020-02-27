#include <bits/stdc++.h>

using namespace std;

long long pow2(long long a, long long b) {
    long long result = 1;
    for(int i = 0; i < b; ++i) result *= a;
    return result;
}

int main() {
    long long Q, N;
    cin >> Q;
    while(Q-- > 0) {
        cin >> N;
        long long next_power = static_cast<long long>(round(ceil(log(N)/log(3))));
        cout << "next " << next_power << endl;
        long long smaller_sum = 0;
        for(long long p = next_power-1; p >= 0; --p) {
            smaller_sum += pow2(3, p);
        }
        cout << "smaller " << smaller_sum << endl;
        if(N >= pow2(3, next_power)-smaller_sum) {
            cout << pow2(3, next_power) << endl;
        } else {
            long long leftover = N;
            for(long long p = next_power-1; p >= 0; --p) {
                if(leftover >= pow2(3, p)) {
                    leftover -= pow2(3, p);
                }
            }
            cout << N + leftover << endl;
        }
    }
}