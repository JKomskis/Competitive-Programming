#include <bits/stdc++.h>

using namespace std;

class intcode {
    vector<long long> prgm;
    long long i;
    queue<long long> input_buffer;
    queue<long long> output_buffer;
    long long relative_base = 0;

    long long get_param(long long ii, long long &modes) {
        long long to_return = 0;
        if(modes%10 == 0) {
            to_return = prgm[ii];
        } else if(modes%10 == 1) {
            to_return = ii;
        } else if(modes%10 == 2) {
            to_return = relative_base + prgm[ii];
        }
        modes /= 10;
        return to_return;
    }

    long long get_input() {
        if(input_buffer.empty()) {
            return -1;
            long long n;
            cout << "Input from user:" << endl;
            cin >> n;
            return n;
        } else {
            long long n = input_buffer.front();
            input_buffer.pop();
            return n;
        }
    }

    public:
        intcode(vector<long long> prgm, queue<long long> input_buffer) : prgm(move(prgm)), i(0), 
                                                                         input_buffer(move(input_buffer)),
                                                                         relative_base(0) {
            this->prgm.resize(8192, 0);
                                                                         }

        int run_program() {
            int ret_code;
            do {
               ret_code = step();
            } while(ret_code == 0);
            return ret_code;
        }

        int step() {
            //cout << "i " << i << " prgm[i] " << prgm[i] << endl;
            long long opcode = prgm[i]%100;
            long long modes = prgm[i]/100;
            if(opcode == 99) return 1;
            else if(opcode == 1) {
                //cout << prgm[i+1] << " " << prgm[i+2] << " " << prgm[i+3] << endl;
                long long param1 = get_param(i+1, modes);
                long long param2 = get_param(i+2, modes);
                long long param3 = get_param(i+3, modes);
                //cout << param1 << " " << param2 << " " << param3 << endl;
                
                if(param1 >= 0 && param2 >= 0 && param3 >= 0)
                    prgm[param3] = prgm[param1] + prgm[param2];
                i += 4;
            } else if(opcode == 2) {
                long long param1 = get_param(i+1, modes);
                long long param2 = get_param(i+2, modes);
                long long param3 = get_param(i+3, modes);
                
                if(param1 >= 0 && param2 >= 0 && param3 >= 0) 
                    prgm[param3] = prgm[param1] * prgm[param2];
                i += 4;
            } else if(opcode == 3) {
                long long param1 = get_param(i+1, modes);
                if(input_buffer.empty()) return 2;
                
                if(param1 >= 0)
                    prgm[param1] = get_input();
                i += 2;
            } else if(opcode == 4) {
                long long param1 = get_param(i+1, modes);
                
                if(param1 >= 0)
                    output_buffer.push(prgm[param1]);
                i += 2;
            } else if(opcode == 5) {
                long long param1 = get_param(i+1, modes);
                long long param2 = get_param(i+2, modes);
                
                if(param1 >= 0 && param2 >= 0)
                    if(prgm[param1] != 0) i = prgm[param2];
                else i += 3;
            } else if(opcode == 6) {
                long long param1 = get_param(i+1, modes);
                long long param2 = get_param(i+2, modes);
                
                if(param1 >= 0 && param2 >= 0)
                    if(prgm[param1] == 0) i = prgm[param2];
                else i += 3;
            } else if(opcode == 7) {
                long long param1 = get_param(i+1, modes);
                long long param2 = get_param(i+2, modes);
                long long param3 = get_param(i+3, modes);
                
                if(param1 >= 0 && param2 >= 0 && param3 >= 0)
                    prgm[param3] = prgm[param1] < prgm[param2] ? 1 : 0;
                i += 4;
            } else if(opcode == 8) {
                long long param1 = get_param(i+1, modes);
                long long param2 = get_param(i+2, modes);
                long long param3 = get_param(i+3, modes);
                
                if(param1 >= 0 && param2 >= 0 && param3 >= 0)
                    prgm[param3] = prgm[param1] == prgm[param2] ? 1 : 0;
                i += 4;
            } else if(opcode == 9) {
                long long param1 = get_param(i+1, modes);
                
                if(param1 >= 0)
                    relative_base += prgm[param1];
                i += 2;
            }

            return 0;
        }

        void input(long long i) {
            input_buffer.push(i);
        }

        void input(string str) {
            for(char c: str) {
                input(c);
            }
        }

        bool has_output() {
            return !output_buffer.empty();
        }

        int output_queue_size() {
            return output_buffer.size();
        }

        int input_queue_size() {
            return input_buffer.size();
        }

        long long get_output() {
            assert(!output_buffer.empty());
            long long n = output_buffer.front();
            output_buffer.pop();
            return n;
        }
};