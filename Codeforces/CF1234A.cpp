#include <bits/stdc++.h>

using namespace std;

int main() {
    int Q;
    cin >> Q;
    while(Q-- > 0) {
        int N;
        cin >> N;
        int sum = 0;
        for(int i = 0; i < N; ++i) {
            int item;
            cin >> item;
            sum += item;
        }

        while(sum % N != 0) ++sum;
        cout << sum/N << endl;
    }
}