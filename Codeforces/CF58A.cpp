#include <bits/stdc++.h>

using namespace std;

int main() {
    string hello = "hello";
    int idx = 0;
    string input;
    cin >> input;
    for(int i = 0; i < input.size(); ++i) {
        if(input[i] == hello[idx]) {
            ++idx;
        }
    }

    cout << (idx == 5 ? "YES" : "NO") << endl;
}