#include <bits/stdc++.h>

using namespace std;

int get_param(vector<int> &prgm, int i, int &modes) {
    int to_return = 0;
    if(modes%10 == 0) {
        to_return = prgm[i];
    } else {
        to_return = i;
    }
    modes /= 10;
    return to_return;
}

int get_input(queue<int> &input_buffer) {
    if(input_buffer.empty()) {
        int n;
        cout << "Input from user:" << endl;
        cin >> n;
        return n;
    } else {
        int n = input_buffer.front();
        input_buffer.pop();
        return n;
    }
}

void run_program(vector<int> prgm, queue<int> &input_buffer, vector<int> &output_buffer) {
    for(int i = 0; i < prgm.size();) {
        //cout << "i " << i << " prgm[i] " << prgm[i] << endl;
        int opcode = prgm[i]%100;
        int modes = prgm[i]/100;
        if(opcode == 99) break;
        else if(opcode == 1) {
            //cout << prgm[i+1] << " " << prgm[i+2] << " " << prgm[i+3] << endl;
            int param1 = get_param(prgm, i+1, modes);
            int param2 = get_param(prgm, i+2, modes);
            int param3 = get_param(prgm, i+3, modes);
            //cout << param1 << " " << param2 << " " << param3 << endl;
            
            prgm[param3] = prgm[param1] + prgm[param2];
            i += 4;
        } else if(opcode == 2) {
            int param1 = get_param(prgm, i+1, modes);
            int param2 = get_param(prgm, i+2, modes);
            int param3 = get_param(prgm, i+3, modes);
            
            prgm[param3] = prgm[param1] * prgm[param2];
            i += 4;
        } else if(opcode == 3) {
            int param1 = get_param(prgm, i+1, modes);
            prgm[param1] = get_input(input_buffer);
            i += 2;
        } else if(opcode == 4) {
            int param1 = get_param(prgm, i+1, modes);
            output_buffer.push_back(prgm[param1]);
            i += 2;
        } else if(opcode == 5) {
            int param1 = get_param(prgm, i+1, modes);
            int param2 = get_param(prgm, i+2, modes);
            if(prgm[param1] != 0) i = prgm[param2];
            else i += 3;
        } else if(opcode == 6) {
            int param1 = get_param(prgm, i+1, modes);
            int param2 = get_param(prgm, i+2, modes);
            if(prgm[param1] == 0) i = prgm[param2];
            else i += 3;
        } else if(opcode == 7) {
            int param1 = get_param(prgm, i+1, modes);
            int param2 = get_param(prgm, i+2, modes);
            int param3 = get_param(prgm, i+3, modes);
            
            prgm[param3] = prgm[param1] < prgm[param2] ? 1 : 0;
            i += 4;
        } else if(opcode == 8) {
            int param1 = get_param(prgm, i+1, modes);
            int param2 = get_param(prgm, i+2, modes);
            int param3 = get_param(prgm, i+3, modes);
            
            prgm[param3] = prgm[param1] == prgm[param2] ? 1 : 0;
            i += 4;
        }
    }
}

int main() {
    vector<int> prgm = {3,8,1001,8,10,8,105,1,0,0,21,42,67,76,89,110,191,272,353,434,99999,3,9,102,2,9,9,1001,9,2,9,1002,9,2,9,1001,9,2,9,4,9,99,3,9,1001,9,4,9,102,4,9,9,101,3,9,9,1002,9,2,9,1001,9,4,9,4,9,99,3,9,102,5,9,9,4,9,99,3,9,1001,9,3,9,1002,9,3,9,4,9,99,3,9,102,3,9,9,101,2,9,9,1002,9,3,9,101,5,9,9,4,9,99,3,9,1001,9,2,9,4,9,3,9,102,2,9,9,4,9,3,9,1001,9,1,9,4,9,3,9,102,2,9,9,4,9,3,9,1001,9,1,9,4,9,3,9,102,2,9,9,4,9,3,9,1002,9,2,9,4,9,3,9,1002,9,2,9,4,9,3,9,1002,9,2,9,4,9,3,9,1002,9,2,9,4,9,99,3,9,102,2,9,9,4,9,3,9,101,1,9,9,4,9,3,9,101,1,9,9,4,9,3,9,102,2,9,9,4,9,3,9,1002,9,2,9,4,9,3,9,1002,9,2,9,4,9,3,9,101,2,9,9,4,9,3,9,101,1,9,9,4,9,3,9,101,2,9,9,4,9,3,9,101,2,9,9,4,9,99,3,9,102,2,9,9,4,9,3,9,102,2,9,9,4,9,3,9,1002,9,2,9,4,9,3,9,102,2,9,9,4,9,3,9,101,1,9,9,4,9,3,9,102,2,9,9,4,9,3,9,101,2,9,9,4,9,3,9,101,2,9,9,4,9,3,9,1001,9,1,9,4,9,3,9,101,2,9,9,4,9,99,3,9,102,2,9,9,4,9,3,9,1001,9,2,9,4,9,3,9,1001,9,1,9,4,9,3,9,101,1,9,9,4,9,3,9,102,2,9,9,4,9,3,9,101,2,9,9,4,9,3,9,101,2,9,9,4,9,3,9,1002,9,2,9,4,9,3,9,101,1,9,9,4,9,3,9,1002,9,2,9,4,9,99,3,9,1002,9,2,9,4,9,3,9,1001,9,1,9,4,9,3,9,1002,9,2,9,4,9,3,9,1001,9,1,9,4,9,3,9,102,2,9,9,4,9,3,9,102,2,9,9,4,9,3,9,1001,9,1,9,4,9,3,9,1001,9,2,9,4,9,3,9,1001,9,1,9,4,9,3,9,101,2,9,9,4,9,99};
    // string input;
    // while(getline(cin, input, ',')) {
    //     prgm.push_back(stoi(input));
    // }
    int ans = -0x3f3f3f3f;
    vector<int> phase_settings = {0, 1, 2, 3, 4};
    do {
        int amp_input = 0;
        for(int phase: phase_settings) {
            queue<int> input_queue({phase, amp_input});
            vector<int> output_queue;
            run_program(prgm, input_queue, output_queue);
            amp_input = output_queue[0];
        }
        ans = max(ans, amp_input);
    } while(next_permutation(begin(phase_settings), end(phase_settings)));

    cout << ans << endl;
    
}