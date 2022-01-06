#include <bits/stdc++.h>

using namespace std;

int main() {
    int T;
    cin >> T;
    string temp;
    getline(cin, temp); // get new line

    while(T-- > 0) {
        list<char> line;
        list<char>::iterator curr_pos = begin(line);
        string input;
        getline(cin, input);
        for(char c: input) {
            if(c == '<') {
                if(!line.empty() && curr_pos != begin(line)) {
                    curr_pos = line.erase(prev(curr_pos));
                }
            } else if(c == '[') {
                curr_pos = begin(line);
            } else if(c == ']') {
                curr_pos = end(line);
            } else {
                curr_pos = next(line.insert(curr_pos, c));
            }
        }
        for(char c: line) {
            cout << c;
        }
        cout << endl;
    }
}