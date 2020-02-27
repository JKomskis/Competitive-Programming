#include <bits/stdc++.h>

using namespace std;

int main() {
    int sum = 0;
    int num = 0;
    while(cin >> num) {
        while(num > 0) {
            if(num/3-2 <= 0) break;
            sum += num/3 - 2;
            num = num/3 - 2;
        }
    }

    cout << sum;
}