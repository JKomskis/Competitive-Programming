#include <bits/stdc++.h>

using namespace std;

int main() {
    string line;
    while(getline(cin, line)) {
        for(char &c: line) {
            c = tolower(c);
        }

        if(line.find("problem") != string::npos) {
            cout << "yes\n";
        } else {
            cout << "no\n";
        }
    }
}