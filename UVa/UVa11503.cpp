#include <bits/stdc++.h>

using namespace std;

int id[200000];
int size[200000];

int find(int i) {
    while(i != id[i]) {
        id[i] = id[id[i]];
        i = id[i];
    }
    return i;
}

void unite(int p, int q) {
    int i = find(p);
    int j = find(q);

    if(i == j) return;

    if(size[i] < size[j]) {
        id[i] = j;
        size[j] += size[i];
    } else {
        id[j] = i;
        size[i] += size[j];
    }
}

int main() {
    int cases;
    cin >> cases;
    while(cases-- > 0) {
        int F;
        cin >> F;
        unordered_map<string, int> person_id;
        for(int i = 0; i < 200000; ++i) {
            id[i] = i;
            size[i] = 1;
        }
        while(F-- > 0) {
            string a, b;
            cin >> a >> b;
            if(person_id.count(a) == 0) {
                person_id[a] = person_id.size();
            }
            if(person_id.count(b) == 0) {
                person_id[b] = person_id.size();
            }
            unite(person_id[a], person_id[b]);
            cout << size[find(person_id[a])] << endl;
        }
    }
}