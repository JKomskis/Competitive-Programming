#include <bits/stdc++.h>

using namespace std;

int main() {
    int C;
    cin >> C;
    while(C-- > 0) {
        int N;
        cin >> N;
        vector<int> nums;
        double avg = 0;
        for(int i = 0; i < N; ++i) {
            int temp;
            cin >> temp;
            nums.push_back(temp);
            avg += temp;
        }
        avg /= N;
        int num_above_avg = 0;
        for(int i = 0; i < N; ++i) {
            if(nums[i] > avg) {
                ++num_above_avg;
            }
        }
        printf("%.3f%\n", static_cast<double>(num_above_avg)/N*100);
    }
}