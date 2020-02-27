#include <bits/stdc++.h>

using namespace std;

int main() {
    string input;
    cin >> input;

    int prev1 = 1, prev2 = 1;
    if(input[0] == 'w' || input[0] == 'm') {
        cout << "0";
        return 0;
    }
    for(int i = 1; i < input.length(); ++i) {
        if(input[i] == 'w' || input[i] == 'm') {
            cout << "0";
            return 0;
        }
        int temp = prev2;
        if((input[i] == 'n' && input[i-1] == 'n')
            || (input[i] == 'u' && input[i-1] == 'u')) {
                temp = prev1 + prev2;
        }
        prev1 = prev2 % 1000000007;
        prev2 = temp % 1000000007;
    }

    cout << prev2;
}