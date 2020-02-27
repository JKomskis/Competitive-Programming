#include <bits/stdc++.h>

using namespace std;

int main() {
    string input = "", input2;
    cin >> input2;
    for(int i = 0; i < 10000; ++i) {
        input += input2;
    }

    int offset = stoi(input2.substr(0, 7));

    vector<int> base_pattern = {0, 1, 0, -1};
    string phase_input = input;
    for(int phase = 0; phase < 100; ++phase) {
        cout << phase << endl;
        string output(static_cast<size_t>(offset), '0');
        int sum = 0;
        for(int i = offset; i < phase_input.size(); ++i) {

            if(sum == 0) {
                for(int j = offset; j < phase_input.size(); ++j) {
                    //cout << phase_input[j] - '0' << "*" << base_pattern[(j+1)/(i+1) % 4] << " + ";
                    sum += (phase_input[j]-'0') * base_pattern[(j+1)/(i+1) % 4];
                }
            } else {
                sum -= (phase_input[i-1]-'0');
            }
            //cout << " = " << sum << endl;
            sum = abs(sum);
            output.push_back('0' + (sum % 10));
        }
        //cout << output << endl;
        phase_input = output;
    }

    //cout << phase_input << endl;
    cout << phase_input.substr(offset, 8) << endl;
}

/*
  0 1 2 3 4 5 6 7 8 9 10 11
0 1 0 -1 0 1 0 -1 0 1 0 -1
0 0 1 1 0 0 -1 -1 0 0 1 1
0 0 0 1 1 1 0 0 0 -1 -1 -1
*/