#include <bits/stdc++.h>

using namespace std;
vector<vector<int>> indices = {{0, 1, 2, 3},
                                {3, 4, 5, 6},
                                {6, 7, 8, 0},
                                {9, 10, 1, 8},
                                {10, 11, 2, 4},
                                {11, 5, 7, 9}};
int target;

long long solve(int nums[], int partial[], int index, int bitmask) {
    //cout << "index " << index << " bitmask " << bitmask << "\n";
    if(index == 4) {
        int sum = 0;
        for(auto index: indices[0]) {
            sum += partial[index];
        }
        if(sum != target) return 0;
    }
    if(index == 7) {
        int sum = 0;
        for(auto index: indices[1]) {
            sum += partial[index];
        }
        if(sum != target) return 0;
    }
    if(index == 9) {
        int sum = 0;
        for(auto index: indices[2]) {
            sum += partial[index];
        }
        if(sum != target) return 0;
    }
    if(index == 11) {
        int sum = 0;
        for(auto index: indices[3]) {
            sum += partial[index];
        }
        if(sum != target) return 0;
    }
    if(index == 12) {
        int sum = 0;
        for(auto index: indices[4]) {
            sum += partial[index];
        }
        if(sum != target) return 0;
        sum = 0;
        for(auto index: indices[5]) {
            sum += partial[index];
        }
        if(sum != target) return 0;
        return 1;
    }

    long long ans = 0;
    for(int i = 0; i < 12; ++i) {
        if((bitmask & (1 << i)) == 0) {
            partial[index] = nums[i];
            ans += solve(nums, partial, index+1, bitmask | (1 << i));
            partial[index] = 0;
        }
    }
    //cout << "index " << index << " bitmask " << bitmask << " ans " << ans << "\n";
    return ans;


}

int main() {
    int nums[12];
    int partial[12];
    int sum = 0;
    for(int i = 0; i < 12; ++i) {
        cin >> nums[i];
        sum += nums[i];
    }
    while(sum != 0) {
        if(sum % 3 != 0) {
            cout << "0\n";
        } else {
            target = sum / 3;
            memset(partial, 0, sizeof(partial[0]) * 12);
            long long ans = solve(nums, partial, 0, 0);
            cout << (ans/12) << "\n";
        }

        sum = 0;
        for(int i = 0; i < 12; ++i) {
            cin >> nums[i];
            sum += nums[i];
        }
    }

}