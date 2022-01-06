#include <bits/stdc++.h>

using namespace std;

int main() {
    int n, nums[100000], min_val = 0x3f3f3f3f, min_val_idx = -1;
    cin >> n;

    for(int i = 0; i < n; ++i) {
        cin >> nums[i];
        if(nums[i] >= 0) {
            nums[i] = -nums[i] - 1;
        }
        if(nums[i] < min_val) {
            min_val = nums[i];
            min_val_idx = i;
        }
    }

    if(n % 2 == 1) {
        nums[min_val_idx] = -nums[min_val_idx] - 1;
    }

    for(int i = 0; i < n; ++i) {
        cout << nums[i] << " ";
    }
}