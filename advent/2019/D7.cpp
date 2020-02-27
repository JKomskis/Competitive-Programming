#include <bits/stdc++.h>

using namespace std;

bool digits_increasing(string str) {
    for(int idx = 1; idx < str.length(); ++idx) {
        if(str[idx] < str[idx-1]) return false;
    }
    return true;
}

bool repeat(string str) {
    for(int idx = 1; idx < str.length(); ++idx) {
        if(str[idx] == str[idx-1]) return true;
    }
    return false;
}

int main() {
    int lo = 248345, hi = 746315;

    int ans = 0;
    for(int i = lo; i <= hi; ++i) {
        string str = to_string(i);
        if(digits_increasing(str) && repeat(str)) ++ans;
    }
    cout << ans << endl;
}