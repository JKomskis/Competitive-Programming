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
        if(str[idx] == str[idx-1]) {
            int b = idx-1, e = idx;
            while(b > 0 && str[b] == str[b-1]) --b;
            while(e < str.length() && str[e] == str[e+1]) ++e;
            //cout << "idx " << idx << " " << b << " " << e << endl;
            if(e-b == 1) return true;
        }
    }
    return false;
}

int main() {
    int lo = 248345, hi = 746315;
    //int lo = 111111, hi = 111121;

    int ans = 0;
    for(int i = lo; i <= hi; ++i) {
        string str = to_string(i);
        if(digits_increasing(str) && repeat(str)) {
            cout << i << endl;
            ++ans;
        }
    }
    cout << ans << endl;
}