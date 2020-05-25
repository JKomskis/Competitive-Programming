#include <bits/stdc++.h>

using namespace std;

int main() {
    string s;
    cin >> s;
    int width = pow(2, s.length());
    int x = 0, y = 0;
    for(int i = 0; i < s.length(); ++i) {
        if(s[i] == '1') {
            x += width/2;
        } else if(s[i] == '2') {
            y += width/2;
        } else if(s[i] == '3') {
            x += width/2;
            y += width/2;
        }
        width /= 2;
    }

    cout << s.length() << " " << x << " " << y << endl;
}