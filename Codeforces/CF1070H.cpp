#include <bits/stdc++.h>
using namespace std;

int main()
{
    int N;
    cin >> N;
    unordered_map<string, int> freq_map;
    unordered_map<string, string> representative;
    for (int i = 0; i < N; ++i)
    {
        string input;
        cin >> input;
        unordered_set<string> added_parts;
        for (int s = 0; s < input.length(); ++s)
        {
            for (int t = s; t < input.length(); ++t)
            {
                string part = input.substr(s, t - s + 1);
                if (added_parts.count(part) == 0)
                {
                    ++freq_map[part];
                    representative[part] = input;
                    added_parts.insert(part);
                }
            }
        }
    }

    int Q;
    cin >> Q;
    for (int i = 0; i < Q; ++i)
    {
        string query;
        cin >> query;
        if (freq_map[query] == 0)
        {
            cout << "0 -" << endl;
        }
        else
        {
            cout << freq_map[query] << " " << representative[query] << endl;
        }
    }
}