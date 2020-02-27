#include <bits/stdc++.h>

using namespace std;

int main() {
    string input;
    cin >> input;

    vector<int> base_pattern = {0, 1, 0, -1};
    string phase_input = input;
    for(int phase = 0; phase < 100; ++phase) {
        string output = "";
        for(int i = 0; i < phase_input.size(); ++i) {
            int sum = 0;
            for(int j = 0; j < phase_input.size(); ++j) {
                //cout << phase_input[j] - '0' << "*" << base_pattern[(j+1)/(i+1) % 4] << " + ";
                sum += (phase_input[j]-'0') * base_pattern[(j+1)/(i+1) % 4];
            }
            //cout << " = " << sum << endl;
            sum = abs(sum);
            output.push_back('0' + (sum % 10));
        }
        cout << output << endl;
        phase_input = output;
    }

    cout << phase_input << endl;
}

/*
  0 1 2 3 4 5 6 7 8 9 10 11
0 1 0 -1 0 1 0 -1 0 1 0 -1
0 0 1 1 0 0 -1 -1 0 0 1 1
0 0 0 1 1 1 0 0 0 -1 -1 -1
*/