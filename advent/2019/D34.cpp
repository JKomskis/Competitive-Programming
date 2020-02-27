#include <bits/stdc++.h>
#include "intcode.cpp"

using namespace std;

string movements_str(vector<pair<char, int>> movements) {
    string str = "";
    for(auto p: movements) {
        str += p.first;
        str += ",";
        str += to_string(p.second);
        str += ",";
    }
    str.pop_back();
    return str;
}

string main_movements_str(vector<char> movements) {
    string str = "";
    for(auto p: movements) {
        str += p;
        str += ",";
    }
    str.pop_back();
    return str;
}

bool movements_equal(vector<pair<char, int>> a, vector<pair<char, int>> b) {
    // if(a.size() != b.size()) return false;
    // for(int i = 0; i < a.size(); ++i) {
    //     if(a[i].first != b[i].first || a[i].second != b[i].second) {
    //         return false;
    //     }
    // }
    // return true;
    return movements_str(a) == movements_str(b);
}

int main() {
    vector<vector<char>> grid = {{}};
    vector<long long> prgm = {2,330,331,332,109,4278,1101,0,1182,16,1102,1485,1,24,102,1,0,570,1006,570,36,102,1,571,0,1001,570,-1,570,1001,24,1,24,1105,1,18,1008,571,0,571,1001,16,1,16,1008,16,1485,570,1006,570,14,21102,1,58,0,1105,1,786,1006,332,62,99,21101,0,333,1,21101,0,73,0,1106,0,579,1101,0,0,572,1102,1,0,573,3,574,101,1,573,573,1007,574,65,570,1005,570,151,107,67,574,570,1005,570,151,1001,574,-64,574,1002,574,-1,574,1001,572,1,572,1007,572,11,570,1006,570,165,101,1182,572,127,1002,574,1,0,3,574,101,1,573,573,1008,574,10,570,1005,570,189,1008,574,44,570,1006,570,158,1105,1,81,21102,340,1,1,1105,1,177,21102,477,1,1,1106,0,177,21102,514,1,1,21101,0,176,0,1105,1,579,99,21102,184,1,0,1105,1,579,4,574,104,10,99,1007,573,22,570,1006,570,165,1002,572,1,1182,21101,0,375,1,21102,1,211,0,1105,1,579,21101,1182,11,1,21101,222,0,0,1106,0,979,21102,1,388,1,21101,0,233,0,1105,1,579,21101,1182,22,1,21101,244,0,0,1106,0,979,21101,401,0,1,21102,1,255,0,1105,1,579,21101,1182,33,1,21101,0,266,0,1106,0,979,21101,414,0,1,21101,277,0,0,1106,0,579,3,575,1008,575,89,570,1008,575,121,575,1,575,570,575,3,574,1008,574,10,570,1006,570,291,104,10,21101,0,1182,1,21102,1,313,0,1105,1,622,1005,575,327,1101,0,1,575,21102,1,327,0,1106,0,786,4,438,99,0,1,1,6,77,97,105,110,58,10,33,10,69,120,112,101,99,116,101,100,32,102,117,110,99,116,105,111,110,32,110,97,109,101,32,98,117,116,32,103,111,116,58,32,0,12,70,117,110,99,116,105,111,110,32,65,58,10,12,70,117,110,99,116,105,111,110,32,66,58,10,12,70,117,110,99,116,105,111,110,32,67,58,10,23,67,111,110,116,105,110,117,111,117,115,32,118,105,100,101,111,32,102,101,101,100,63,10,0,37,10,69,120,112,101,99,116,101,100,32,82,44,32,76,44,32,111,114,32,100,105,115,116,97,110,99,101,32,98,117,116,32,103,111,116,58,32,36,10,69,120,112,101,99,116,101,100,32,99,111,109,109,97,32,111,114,32,110,101,119,108,105,110,101,32,98,117,116,32,103,111,116,58,32,43,10,68,101,102,105,110,105,116,105,111,110,115,32,109,97,121,32,98,101,32,97,116,32,109,111,115,116,32,50,48,32,99,104,97,114,97,99,116,101,114,115,33,10,94,62,118,60,0,1,0,-1,-1,0,1,0,0,0,0,0,0,1,24,26,0,109,4,1201,-3,0,587,20102,1,0,-1,22101,1,-3,-3,21102,1,0,-2,2208,-2,-1,570,1005,570,617,2201,-3,-2,609,4,0,21201,-2,1,-2,1105,1,597,109,-4,2105,1,0,109,5,2102,1,-4,629,21001,0,0,-2,22101,1,-4,-4,21101,0,0,-3,2208,-3,-2,570,1005,570,781,2201,-4,-3,653,20102,1,0,-1,1208,-1,-4,570,1005,570,709,1208,-1,-5,570,1005,570,734,1207,-1,0,570,1005,570,759,1206,-1,774,1001,578,562,684,1,0,576,576,1001,578,566,692,1,0,577,577,21102,1,702,0,1106,0,786,21201,-1,-1,-1,1105,1,676,1001,578,1,578,1008,578,4,570,1006,570,724,1001,578,-4,578,21102,731,1,0,1106,0,786,1105,1,774,1001,578,-1,578,1008,578,-1,570,1006,570,749,1001,578,4,578,21101,0,756,0,1106,0,786,1105,1,774,21202,-1,-11,1,22101,1182,1,1,21101,774,0,0,1106,0,622,21201,-3,1,-3,1105,1,640,109,-5,2106,0,0,109,7,1005,575,802,21002,576,1,-6,21001,577,0,-5,1106,0,814,21101,0,0,-1,21102,0,1,-5,21102,1,0,-6,20208,-6,576,-2,208,-5,577,570,22002,570,-2,-2,21202,-5,57,-3,22201,-6,-3,-3,22101,1485,-3,-3,1202,-3,1,843,1005,0,863,21202,-2,42,-4,22101,46,-4,-4,1206,-2,924,21102,1,1,-1,1105,1,924,1205,-2,873,21101,35,0,-4,1105,1,924,2101,0,-3,878,1008,0,1,570,1006,570,916,1001,374,1,374,1202,-3,1,895,1101,0,2,0,2101,0,-3,902,1001,438,0,438,2202,-6,-5,570,1,570,374,570,1,570,438,438,1001,578,558,922,20101,0,0,-4,1006,575,959,204,-4,22101,1,-6,-6,1208,-6,57,570,1006,570,814,104,10,22101,1,-5,-5,1208,-5,49,570,1006,570,810,104,10,1206,-1,974,99,1206,-1,974,1101,1,0,575,21101,973,0,0,1106,0,786,99,109,-7,2105,1,0,109,6,21102,1,0,-4,21102,0,1,-3,203,-2,22101,1,-3,-3,21208,-2,82,-1,1205,-1,1030,21208,-2,76,-1,1205,-1,1037,21207,-2,48,-1,1205,-1,1124,22107,57,-2,-1,1205,-1,1124,21201,-2,-48,-2,1105,1,1041,21102,-4,1,-2,1106,0,1041,21102,1,-5,-2,21201,-4,1,-4,21207,-4,11,-1,1206,-1,1138,2201,-5,-4,1059,1202,-2,1,0,203,-2,22101,1,-3,-3,21207,-2,48,-1,1205,-1,1107,22107,57,-2,-1,1205,-1,1107,21201,-2,-48,-2,2201,-5,-4,1090,20102,10,0,-1,22201,-2,-1,-2,2201,-5,-4,1103,1202,-2,1,0,1106,0,1060,21208,-2,10,-1,1205,-1,1162,21208,-2,44,-1,1206,-1,1131,1105,1,989,21102,1,439,1,1106,0,1150,21102,1,477,1,1105,1,1150,21102,1,514,1,21102,1,1149,0,1106,0,579,99,21101,0,1157,0,1106,0,579,204,-2,104,10,99,21207,-3,22,-1,1206,-1,1138,1202,-5,1,1176,2101,0,-4,0,109,-6,2106,0,0,14,11,46,1,9,1,46,1,9,1,46,1,9,1,46,1,9,1,46,1,9,1,46,1,9,1,46,1,9,1,44,13,44,1,1,1,54,1,1,1,54,1,1,1,54,1,1,9,46,1,9,1,46,1,9,1,46,1,9,1,46,1,9,1,11,13,22,1,9,1,11,1,11,1,22,1,9,1,11,1,9,11,14,1,9,1,11,1,9,1,1,1,7,1,14,9,1,1,11,1,9,1,1,1,7,1,22,1,1,1,11,1,9,1,1,1,7,1,22,1,1,1,11,1,9,1,1,1,7,1,22,1,1,1,11,1,9,1,1,1,7,1,22,1,1,13,9,1,1,1,7,1,22,1,23,1,1,1,7,1,14,13,19,13,12,1,7,1,25,1,7,1,1,1,12,1,7,1,25,9,1,1,12,1,7,1,35,1,12,1,7,1,35,1,12,1,7,1,35,1,8,13,35,1,8,1,3,1,43,14,43,2,7,1,47,2,7,1,37,9,1,2,7,1,37,1,7,1,1,2,7,1,35,14,7,1,35,1,1,1,7,1,2,1,7,1,35,1,1,1,7,1,2,1,7,1,35,1,1,1,7,1,2,1,7,1,35,1,1,1,7,1,2,1,7,1,35,1,1,1,7,1,2,9,35,1,1,1,7,1,46,1,1,1,7,1,46,11,48,1,44,13,10};
    auto computer = intcode(prgm, {});

    computer.run_program();
    int row = 0;
    while(computer.has_output()) {
        char c = computer.get_output();
        if(c == '\n') {
            grid.push_back({});
            ++row;
            if(row == 49) break;
        } else {
            grid[grid.size()-1].push_back(c);
        }
    }
    cout << grid.size() << " " << grid[0].size() << endl;
    while(grid[grid.size()-1].size() == 0) grid.pop_back();

    for(int r = 0; r < grid.size(); ++r) {
        for(int c = 0; c < grid[r].size(); ++c) {
            cout << grid[r][c];
        }
        cout << endl;
    }

    cout << "Grid saved" << endl;
    while(computer.has_output()) {
        char c = computer.get_output();
        cout << c;
    }

    int curr_r, curr_c;
    int dir = 0; // 0 - up, 1 - right, 2 - down, 3 - left
    for(int r = 0; r < grid.size(); ++r) {
        for(int c = 0; c < grid[r].size(); ++c) {
            if(grid[r][c] == '^') {
                curr_r = r;
                curr_c = c;
            }
        }
    }

    vector<pair<char, int>> movements;
    while(true) {
        movements.push_back({'X', 0});
        if(curr_r != 0 && grid[curr_r-1][curr_c] == '#' && dir != 2) {
            if(dir == 1) {
                movements.back().first = 'L';
            } else if(dir == 3) {
                movements.back().first = 'R';
            }
            dir = 0;
            while(curr_r != 0 && grid[curr_r-1][curr_c] == '#') {
                ++movements.back().second;
                --curr_r;
            }
        } else if(curr_r != grid.size()-1 && grid[curr_r+1][curr_c] == '#' && dir != 0) {
            if(dir == 1) {
                movements.back().first = 'R';
            } else if(dir == 3) {
                movements.back().first = 'L';
            }
            dir = 2;
            while(curr_r != grid.size()-1 && grid[curr_r+1][curr_c] == '#') {
                ++movements.back().second;
                ++curr_r;
            }
        } else if(curr_c != 0 && grid[curr_r][curr_c-1] == '#' && dir != 1) {
            if(dir == 0) {
                movements.back().first = 'L';
            } else if(dir == 2) {
                movements.back().first = 'R';
            }
            dir = 3;
            while(curr_c != 0 && grid[curr_r][curr_c-1] == '#') {
                ++movements.back().second;
                --curr_c;
            }
        } else if(curr_c != grid[0].size()-1 && grid[curr_r][curr_c+1] == '#' && dir != 3) {
            if(dir == 0) {
                movements.back().first = 'R';
            } else if(dir == 2) {
                movements.back().first = 'L';
            }
            dir = 1;
            while(curr_c != grid[0].size()-1 && grid[curr_r][curr_c+1] == '#') {
                ++movements.back().second;
                ++curr_c;
            }
        } else {
            movements.pop_back();
            break;
        }
    }
    cout << movements_str(movements) << endl;

    // int best_a_idx = -1, best_b_idx = -1, best_c_idx = -1, best_e_idx = -1;
    // for(int a_idx = 0; a_idx < movements.size(); ++a_idx) {
    //     for(int b_idx = 0; b_idx < movements.size(); ++b_idx) {
    //         for(int c_idx = 0; c_idx < movements.size(); ++c_idx) {
    //             for(int e_idx = 0; e_idx < movements.size(); ++e_idx) {
    //                 vector<pair<char, int>> a_movements(movements.begin()+a_idx, movements.begin()+b_idx);
    //                 vector<pair<char, int>> b_movements(movements.begin()+b_idx, movements.begin()+c_idx);
    //                 vector<pair<char, int>> c_movements(movements.begin()+c_idx, movements.begin()+e_idx);

    //                 if(movements_str(a_movements).length() > 20 || movements_str(b_movements).length() > 20 || movements_str(c_movements).length() > 20) {
    //                     continue;
    //                 }
    //                 if(movements_equal(a_movements, b_movements) || movements_equal(b_movements, c_movements) || movements_equal(c_movements, a_movements)) {
    //                     continue;
    //                 }
    //                 vector<char> main_movements;
    //                 int i = 0;
    //                 while(i < movements.size()) {
    //                     if(movements.size() - i >= a_movements.size() && movements_equal(a_movements, vector<pair<char, int>>(movements.begin()+i, movements.begin()+i+a_movements.size()))) {
    //                         main_movements.push_back('A');
    //                         i += a_movements.size();
    //                     } else if(movements.size() - i >= b_movements.size() && movements_equal(b_movements, vector<pair<char, int>>(movements.begin()+i, movements.begin()+i+b_movements.size()))) {
    //                         main_movements.push_back('B');
    //                         i += b_movements.size();
    //                     } else if(movements.size() - i >= c_movements.size() && movements_equal(b_movements, vector<pair<char, int>>(movements.begin()+i, movements.begin()+i+c_movements.size()))) {
    //                         main_movements.push_back('C');
    //                         i += c_movements.size();
    //                     } else {
    //                         break;
    //                     }
    //                 }
    //                 if(i == movements.size() && main_movements_str(main_movements).length() <= 20) {
    //                     cout << main_movements_str(main_movements) << endl;
    //                     cout << "A: " << movements_str(a_movements) << endl;
    //                     cout << "B: " << movements_str(b_movements) << endl;
    //                     cout << "C: " << movements_str(c_movements) << endl;
    //                     cout << endl;
    //                 }

    //             }
    //         }
    //     }
    // }

    string main_movements = "A,B,A,C,A,A,C,B,C,B\n";
    string A = "L,12,L,8,R,12\n";
    string B = "L,10,L,8,L,12,R,12\n";
    string C = "R,12,L,8,L,10\n";

    computer.input(main_movements);
    computer.input(A);
    computer.input(B);
    computer.input(C);
    computer.input("n\n");

    computer.run_program();
    while(computer.has_output()) {
        long long c = computer.get_output();
        if(c < 128) cout << static_cast<char>(c);
        else cout << c << endl;
    }

}