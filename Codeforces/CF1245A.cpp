#include <bits/stdc++.h>

using namespace std;

int gcd(int a, int b)
{
	if(b == 0) {
        return a;
	} else {
		return gcd(b, a % b);
	}
}

int main() {
    int T;
    cin >> T;
    while(T-- > 0) {
        int a, b;
        cin >> a >> b;

        if(a > b) swap(a, b);
        if(a == 1 || gcd(a, b) == 1) {
            cout << "Finite" << endl;
        } else {
            cout << "Infinite" << endl;
        }
    }
}