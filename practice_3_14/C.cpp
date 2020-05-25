#include <bits/stdc++.h>

using namespace std;

int main() {
    int N, case_num = 1;
    while(cin >> N) {
        vector<int> nums(N);
        for(int i = 0; i < N; ++i) {
            cin >> nums[i];
        }
        sort(begin(nums), end(nums));

        cout << "Case " << case_num++ << ":" << endl;
        int Q;
        cin >> Q;
        for(int q = 0; q < Q; ++q) {
            int target;
            cin >> target;

            int best_sum = 0x3f3f3f3f;
            for(int i = 0; i < N; ++i) {
                int comp = target - nums[i];
                // cout << "first num: " << nums[i] << " comp: " << comp << endl;
                auto closest = lower_bound(begin(nums), end(nums), comp);
                // if(closest != end(nums)) cout << "closest: " << *closest << endl;
                if(closest == end(nums)) --closest;
                if(closest != end(nums)) {
                    if(*closest == nums[i]) {
                        ++closest;
                    }

                    if(closest != end(nums)) {
                        // cout << "closest2: " << *closest << endl;
                        if(abs(target-best_sum) > abs(target-(nums[i] + *closest))) {
                            best_sum = nums[i] + *closest;
                        }
                        if(closest != begin(nums)) {
                            --closest;
                            if(*closest == nums[i]) {
                                if(closest != begin(nums)) {
                                    --closest;
                                    // cout << "closest3: " << *closest << endl;
                                    if(abs(target-best_sum) > abs(target-(nums[i] + *closest))) {
                                        best_sum = nums[i] + *closest;
                                    }
                                }
                            } else {
                                // cout << "closest4: " << *closest << endl;
                                if(abs(target-best_sum) > abs(target-(nums[i] + *closest))) {
                                    best_sum = nums[i] + *closest;
                                }
                            }
                        }
                    }
                }
            }
            cout << "Closest sum to " << target << " is " << best_sum << "." << endl;
        }
    }
}