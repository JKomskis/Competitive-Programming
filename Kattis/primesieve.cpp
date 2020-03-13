#include <bits/stdc++.h>

using namespace std;

const int MAX_PR = 100'000'001;
bitset<MAX_PR> isprime;
vector<int> eratosthenes_sieve(int lim) {
	isprime.set(); isprime[0] = isprime[1] = 0;
	for (int i = 4; i < lim; i += 2) isprime[i] = 0;
	for (int i = 3; i*i < lim; i += 2) if (isprime[i])
		for (int j = i*i; j < lim; j += i*2) isprime[j] = 0;
	vector<int> pr;
	for(int i = 2; i < lim; ++i) if (isprime[i]) pr.push_back(i);
	return pr;
}

int main() {
    int N, Q;
    cin >> N >> Q;
    auto primes = eratosthenes_sieve(N+1);
    cout << primes.size() << endl;
    for(int i = 0; i < Q; ++i) {
        int num;
        cin >> num;
        cout << (isprime[num] ? 1 : 0) << endl;
    }
}