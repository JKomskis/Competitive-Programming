#include <bitset>
#include <vector>
#include <iostream>

using namespace std;

const int MAX_PR = 100000000;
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
    vector<int> primes = eratosthenes_sieve(10000);
    vector<int> primes_prefix(primes.size()+1);
    int sum = 0;
    for(int i = 0; i < primes_prefix.size(); ++i) {
        primes_prefix[i] = sum;
        sum += primes[i];
    }
    primes_prefix.back() = sum;

    int num;
    cin >> num;
    while(num != 0) {
        int lower = 0, upper = 1, ans = 0;
        while(upper < primes.size()) {
            if(primes_prefix[upper] - primes_prefix[lower] < num) {
                ++upper;
            } else if(primes_prefix[upper] - primes_prefix[lower] > num) {
                ++lower;
            } else {
                // cout << lower << " " << upper << " " << ans << endl;
                // cout << num << " " << primes_prefix[lower] << " " << primes_prefix[upper] << endl;
                ++ans;
                ++lower;
            }
        }
        cout << ans << endl;

        cin >> num;
    }
}