#include <bits/stdc++.h>

using namespace std;

int main() {
    int N;
    cin >> N;
    while(N != 0) {
        vector<int> first_list(N), first_list_sorted(N), second_list_sorted(N);
        for(int i = 0; i < N; ++i) {
            cin >> first_list[i];
        }
        for(int i = 0; i < N; ++i) {
            cin >> second_list_sorted[i];
        }
        first_list_sorted = first_list;

        sort(begin(first_list_sorted), end(first_list_sorted));
        sort(begin(second_list_sorted), end(second_list_sorted));
        map<int, int> map;
        for(int i = 0; i < N; ++i) {
            map[first_list_sorted[i]] = second_list_sorted[i];
        }
        for(int i = 0; i < N; ++i) {
            cout << map[first_list[i]] << endl;
        }
        cout << endl;
        cin >> N;
    }
}