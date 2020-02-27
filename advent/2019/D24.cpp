#include <bits/stdc++.h>

using namespace std;

struct point {
    int x, y, z;
};

int main() {
    // vector<point> positions = {{-1, 0, 2},
    //                             {2, -10, -7},
    //                             {4, -8, 8},
    //                             {3, 5, -1}};
    // vector<point> positions = {{-8, -10, 0},
    //                             {5, 5, 10},
    //                             {2, -7, 3},
    //                             {9, -8, -3}};
    vector<point> positions = {{16, -11, 2},
                                {0, -4, 7},
                                {6, 4, -10},
                                {-3, -2, -4}};
    auto orig_positions = positions;
    vector<point> velocities = {{0, 0, 0}, {0, 0, 0}, {0, 0, 0}, {0, 0, 0}};

    long long steps = 1, cycle_x, cycle_y, cycle_z;
    while(true) {
        for(int i = 0; i < positions.size(); ++i) {
            for(int j = i+1; j < positions.size(); ++j) {
                if(positions[i].x < positions[j].x) {
                    ++velocities[i].x;
                    --velocities[j].x;
                } else if(positions[i].x > positions[j].x) {
                    --velocities[i].x;
                    ++velocities[j].x;
                }
            }
        }

        for(int i = 0; i < positions.size(); ++i) {
            positions[i].x += velocities[i].x;
        }

        bool done = true;
        for(int i = 0; i < positions.size(); ++i) {
            if(positions[i].x != orig_positions[i].x || velocities[i].x != 0) {
                done = false;
            }
        }
        if(done) {
            cout << "Cycle x: " << steps << endl;
            cycle_x = steps;
            break;
        }
        ++steps;
    }

    steps = 1;
    while(true) {
        for(int i = 0; i < positions.size(); ++i) {
            for(int j = i+1; j < positions.size(); ++j) {
                if(positions[i].y < positions[j].y) {
                    ++velocities[i].y;
                    --velocities[j].y;
                } else if(positions[i].y > positions[j].y) {
                    --velocities[i].y;
                    ++velocities[j].y;
                }
            }
        }

        for(int i = 0; i < positions.size(); ++i) {
            positions[i].y += velocities[i].y;
        }

        bool done = true;
        for(int i = 0; i < positions.size(); ++i) {
            if(positions[i].y != orig_positions[i].y || velocities[i].y != 0) {
                done = false;
            }
        }
        if(done) {
            cout << "Cycle y: " << steps << endl;
            cycle_y = steps;
            break;
        }
        ++steps;
    }

    steps = 1;
    while(true) {
        for(int i = 0; i < positions.size(); ++i) {
            for(int j = i+1; j < positions.size(); ++j) {
                if(positions[i].z < positions[j].z) {
                    ++velocities[i].z;
                    --velocities[j].z;
                } else if(positions[i].z > positions[j].z) {
                    --velocities[i].z;
                    ++velocities[j].z;
                }
            }
        }

        for(int i = 0; i < positions.size(); ++i) {
            positions[i].z += velocities[i].z;
        }

        bool done = true;
        for(int i = 0; i < positions.size(); ++i) {
            if(positions[i].z != orig_positions[i].z || velocities[i].z != 0) {
                done = false;
            }
        }
        if(done) {
            cout << "Cycle z: " << steps << endl;
            cycle_z = steps;
            break;
        }
        ++steps;
    }
    
    cout << lcm(cycle_x, lcm(cycle_y, cycle_z)) << endl;
}