#include <bits/stdc++.h>

using namespace std;

int main()
{
    int N, W;
    cin >> N >> W;
    int nums[100];
    vector<vector<int>> locs(101);
    for (int i = 0; i < N; ++i)
    {
        cin >> nums[i];
        locs[nums[i]].push_back(i);
    }

    int fills[100];
    for (int i = 0; i < N; ++i)
    {
        int fill_amt = ceil(static_cast<double>(nums[i]) / 2);
        if (W < fill_amt)
        {
            cout << -1;
            return 0;
        }
        else
        {
            W -= fill_amt;
            fills[i] = fill_amt;
        }
    }

    for (int i = 100; i >= 0; --i)
    {
        for (int idx : locs[i])
        {
            int fill_amt = min(i - fills[idx], W);
            fills[idx] += fill_amt;
            W -= fill_amt;
            if (W == 0)
                break;
        }
        if (W == 0)
            break;
    }

    for (int i = 0; i < N; ++i)
    {
        cout << fills[i] << " ";
    }
}