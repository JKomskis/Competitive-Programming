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
    vector<point> positions = {{16, -11, 2},
                                {0, -4, 7},
                                {6, 4, -10},
                                {-3, -2, -4}};
    vector<point> velocities = {{0, 0, 0}, {0, 0, 0}, {0, 0, 0}, {0, 0, 0}};

    int steps = 1000;
    for(int s = 0; s < steps; ++s) {
        for(int i = 0; i < positions.size(); ++i) {
            for(int j = i+1; j < positions.size(); ++j) {
                if(positions[i].x < positions[j].x) {
                    ++velocities[i].x;
                    --velocities[j].x;
                } else if(positions[i].x > positions[j].x) {
                    --velocities[i].x;
                    ++velocities[j].x;
                }
                if(positions[i].y < positions[j].y) {
                    ++velocities[i].y;
                    --velocities[j].y;
                } else if(positions[i].y > positions[j].y) {
                    --velocities[i].y;
                    ++velocities[j].y;
                }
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
            positions[i].x += velocities[i].x;
            positions[i].y += velocities[i].y;
            positions[i].z += velocities[i].z;
        }

        // for(int i = 0; i < positions.size(); ++i) {
        //     cout << positions[i].x << " " << positions[i].y << " " << positions[i].z << "   " << velocities[i].x << " " << velocities[i].y << " " << velocities[i].z << endl;
        // }
        // cout << endl;
    }

    int total_energy = 0;
    for(int i = 0; i < positions.size(); ++i) {
        int pot_energy = abs(positions[i].x) + abs(positions[i].y) + abs(positions[i].z);
        int kin_energy = abs(velocities[i].x) + abs(velocities[i].y) + abs(velocities[i].z);
        total_energy += pot_energy*kin_energy;
    }
    cout << total_energy << endl;
}