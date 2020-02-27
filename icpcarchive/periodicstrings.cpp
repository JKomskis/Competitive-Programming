#include <bits/stdc++.h>

using namespace std;

int main() {
    string input;
    while(cin >> input) {
        for(int i = 1; i <= input.size(); ++i) {
            if(input.size() % i != 0) continue;
            int idx = 0;
            bool works = true;
            for(int j = 0; j < input.size(); ++j, idx=(idx+1)%i) {
                if(input[j] != input[idx]) {
                    works = false;
                    break;
                } else if(((j+1) % i) == 0) {
                    --idx;
                }
            }
            if(works) {
                cout << i << endl;
                break;
            }
        }
    }
}