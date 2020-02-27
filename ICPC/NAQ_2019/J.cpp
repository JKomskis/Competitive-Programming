#include <bits/stdc++.h>

using namespace std;

int main() {
    int N;
    cin >> N;
    vector<long long> cards(N);
    long long prefix_sum = 0;
    long long suffix_sum = 0;
    for(int i = 0; i < N; ++i) {
        cin >> cards[i];
        suffix_sum += cards[i];
    }

    double ans = max((double)prefix_sum, (double)(suffix_sum)/N);
    for(int i = 0; i < N; ++i) {
        prefix_sum += cards[i];
        suffix_sum -= cards[i];

        ans = max(ans, (double)(prefix_sum)/(i+1));
        ans = max(ans, (double)(suffix_sum)/(N-i-1));
    }

    cout << fixed << setprecision(9) << ans;
}