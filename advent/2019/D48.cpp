#include <bits/stdc++.h>

using namespace std;

int main() {
    vector<vector<vector<char>>> grid(501, vector<vector<char>>(5, vector<char>(5, '.')));
    for(int r = 0; r < 5; ++r) {
        for(int c = 0; c < 5; ++c) {
            cin >> grid[250][r][c];
        }
    }

    for(int time = 0; time < 200; ++time) {
        // for(int level = 24; level < 27; ++level) {
        //     for(int r = 0; r < 5; ++r) {
        //         for(int c = 0; c < 5; ++c) {
        //             cout << grid[level][r][c];
        //         }
        //         cout << endl;
        //     }
        //     cout << endl;
        // }
        // cout << "==================" << endl;
        
        vector<vector<vector<char>>> new_grid(501, vector<vector<char>>(5, vector<char>(5, '.')));
        for(int level = 0; level < 501; ++level) {
            for(int r = 0; r < 5; ++r) {
                for(int c = 0; c < 5; ++c) {
                    vector<int> dr = {0, 0, -1, 1};
                    vector<int> dc = {-1, 1, 0, 0};
                    //vector<int> dlevel = {0, 0, 0, 0};
                    vector<int> absr = {};
                    vector<int> absc = {};
                    vector<int> absdlevel = {};
                    // middle
                    if(r == 2 && c == 2) continue;
                    // corners
                    if(r == 0 && c == 0) {
                        dr = {0, 1};
                        dc = {1, 0};
                        //dlevel = {0, 0};
                        absr = {1, 2};
                        absc = {2, 1};
                        absdlevel = {-1, -1};
                    } else if(r == 0 && c == 4) {
                        dr = {0, 1};
                        dc = {-1, 0};
                        //dlevel = {0, 0};
                        absr = {1, 2};
                        absc = {2, 3};
                        absdlevel = {-1, -1};
                    } else if(r == 4 && c == 0) {
                        dr = {0, -1};
                        dc = {1, 0};
                        //dlevel = {0, 0};
                        absr = {2, 3};
                        absc = {1, 2};
                        absdlevel = {-1, -1};
                    } else if(r == 4 && c == 4) {
                        dr = {0, -1};
                        dc = {-1, 0};
                        //dlevel = {0, 0};
                        absr = {2, 3};
                        absc = {3, 2};
                        absdlevel = {-1, -1};
                    }
                    //sides
                    else if(r == 0 && (c == 1 || c == 2 || c == 3)) {
                        dr = {0, 0, 1};
                        dc = {-1, 1, 0};
                        //dlevel = {0, 0};
                        absr = {1};
                        absc = {2};
                        absdlevel = {-1};
                    } else if(r == 4 && (c == 1 || c == 2 || c == 3)) {
                        dr = {0, 0, -1};
                        dc = {-1, 1, 0};
                        //dlevel = {0, 0};
                        absr = {3};
                        absc = {2};
                        absdlevel = {-1};
                    } else if(c == 0 && (r == 1 || r == 2 || r == 3)) {
                        dr = {0, 1, -1};
                        dc = {1, 0, 0};
                        //dlevel = {0, 0};
                        absr = {2};
                        absc = {1};
                        absdlevel = {-1};
                    } else if(c == 4 && (r == 1 || r == 2 || r == 3)) {
                        dr = {0, 1, -1};
                        dc = {-1, 0, 0};
                        //dlevel = {0, 0};
                        absr = {2};
                        absc = {3};
                        absdlevel = {-1};
                    }
                    // insides
                    else if(r == 1 && c == 2) {
                        dr = {-1, 0, 0};
                        dc = {0, -1, 1};
                        //dlevel = {0, 0};
                        absr = {0, 0, 0, 0, 0};
                        absc = {0, 1, 2, 3, 4};
                        absdlevel = {1, 1, 1, 1, 1};
                    } else if(r == 2 && c == 1) {
                        dr = {-1, 1, 0};
                        dc = {0, 0, -1};
                        //dlevel = {0, 0};
                        absr = {0, 1, 2, 3, 4};
                        absc = {0, 0, 0, 0, 0};
                        absdlevel = {1, 1, 1, 1, 1};
                    } else if(r == 2 && c == 3) {
                        dr = {1, -1, 0};
                        dc = {0, 0, 1};
                        //dlevel = {0, 0};
                        absr = {0, 1, 2, 3, 4};
                        absc = {4, 4, 4, 4, 4};
                        absdlevel = {1, 1, 1, 1, 1};
                    } else if(r == 3 && c == 2) {
                        dr = {0, 1, 0};
                        dc = {-1, 0, 1};
                        //dlevel = {0, 0};
                        absr = {4, 4, 4, 4, 4};
                        absc = {0, 1, 2, 3, 4};
                        absdlevel = {1, 1, 1, 1, 1};
                    }

                    int bugs = 0;
                    for(int p = 0; p < dr.size(); ++p) {
                        int new_r = r + dr[p];
                        int new_c = c + dc[p];
                        if(new_r >= 0 && new_r < 5 && new_c >= 0 && new_c < 5 && grid[level][new_r][new_c] == '#') {
                            ++bugs;
                        }
                    }
                    for(int p = 0; p < absr.size(); ++p) {
                        int new_r = absr[p];
                        int new_c = absc[p];
                        int new_level = level + absdlevel[p];
                        if(new_r >= 0 && new_r < 5 && new_c >= 0 && new_c < 5 && new_level >= 0 && new_level < 501
                            && grid[new_level][new_r][new_c] == '#') {
                            ++bugs;
                        }
                    }

                    // cout << r << " " << c << " " << grid[r][c] << " " << bugs << endl;
                    if(grid[level][r][c] == '#' && bugs == 1) {
                        new_grid[level][r][c] = '#';
                    } else if(grid[level][r][c] == '.' && (bugs == 1 || bugs == 2)) {
                        new_grid[level][r][c] = '#';
                    }
                }
            }
        }
        grid = new_grid;
    }

    // for(int level = 24; level < 27; ++level) {
    //     for(int r = 0; r < 5; ++r) {
    //         for(int c = 0; c < 5; ++c) {
    //             cout << grid[level][r][c];
    //         }
    //         cout << endl;
    //     }
    //     cout << endl;
    // }
    // cout << "==================" << endl;

    int ans = 0;
    for(int level = 0; level < 501; ++level) {
        for(int r = 0; r < 5; ++r) {
            for(int c = 0; c < 5; ++c) {
                if(grid[level][r][c] == '#') {
                    ++ans;
                }
            }
        }
    }

    cout << ans << endl;
}