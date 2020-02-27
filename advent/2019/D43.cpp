#include <bits/stdc++.h>

using namespace std;

int main() {
    long long sz = 10007;
    long long pos = 2019;
    string word;
    long long n;
    while(cin >> word) {
        if(word == "deal") {
            cin >> word;
            if(word == "into") {
                cin >> word >> word; // consume rest of line
                pos = (sz-1) - pos;
            } else {
                cin >> word >> n;
                pos = (pos+(pos*(n-1))) % sz;
            }
        } else {
            cin >> n;
            pos = (pos - n) % sz;
        }
    }
    cout << pos << endl;
}

/*

deal into new stack: pos = MAX - pos
Cut N: pos -= N
    if pos < 0 pos += MAX
Cut -N: pos += N
    if pos >= MAX pos -= MAX

Deal with increment 3
MAX = 10
0 1 2 3 4 5 6 7 8 9
0 7 4 1 8 5 2 9 6 3

pox = pos+(2019*N-1) % MAX

*/