#include <bits/stdc++.h>
#define INT_BITS 64
typedef unsigned long long ll;

using namespace std;

ll ROR8(ll x) {
    return (x >> 8)|(x << (INT_BITS - 8));
}

ll ROL3(ll x) {
    return (x << 3)|(x >> (INT_BITS - 3)); 
}

pair<ll, ll> Ri(ll x, ll y, ll k) {
    ll x_ = (ROR8(x) + y) ^ k;
    ll y_ = ROL3(y) ^ x_;
    return {x_, y_};
}

vector<ll> Speck_KS(ll L2, ll L1, ll L0, ll k, ll i) {
    auto p = Ri(L0, k, i);
    ll L2temp = p.first;
    k = p.second;
    L0 = L1;
    L1 = L2;
    L2 = L2temp;
    return {L2,L1,L0,k};
}

int main(){
    string key, plain;
    cin >> key;
    while(key != "end") {
        cin >> plain;

        ll L2 = stoull(key.substr(0, 16), nullptr, 16);
        ll L1 = stoull(key.substr(16, 16), nullptr, 16);
        ll L0 = stoull(key.substr(32, 16), nullptr, 16);
        ll k = stoull(key.substr(48, 16), nullptr, 16);

        ll x = stoull(plain.substr(0, 16), nullptr, 16);
        ll y = stoull(plain.substr(16, 16), nullptr, 16);

        for(ll i = 0; i <= 33; ++i) {
            // cout << "k" << i << " " << hex << k << dec << endl; 
            // cout << "x" << i << " " << hex << x << dec; 
            // cout << " y" << i << " " << hex << y << dec << endl; 
            auto p = Ri(x, y, k);
            x = p.first;
            y = p.second;

            auto ks = Speck_KS(L2,L1,L0,k,i);
            L2 = ks[0];
            L1 = ks[1];
            L0 = ks[2];
            k = ks[3];
        }


        cout << hex << setfill('0') << setw(16) << x << setfill('0') << setw(16) << y << dec << endl;

        cin >> key;
    }

    
}