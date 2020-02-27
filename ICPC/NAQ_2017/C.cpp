#include <stdio.h>
#include <iostream>
using namespace std;

static int *coins;
static int num;
static int *possible;

int foo(int max, int orig, int amt, int num_coins){
	if(amt < 0){
		//cout << "con3" << endl;
		return 37000;
	}
	if(possible[amt] != 37000){
		//cout << "con1" << endl;
		if( possible[orig] > (possible[amt] + num_coins) )
			possible[orig] = possible[amt]+num_coins;
		//cout << "Orig: " << orig << " " << possible[orig] << endl;
		return possible[orig];
	}
	if(amt == 0){
		//cout << "con2" << endl;
		if( possible[orig] > num_coins )
			possible[orig] = num_coins;
		//cout << "Orig: " << orig << " " << possible[orig] << endl;
		return num_coins;
	}
	int f = 5000;
	//cout << "test" << endl;
	for(int k = max; k >= 0; --k){
		//cout << "Foo: " << k << " " << amt-coins[k] << " " << num_coins+1 << endl;
		int p = foo(k, orig, amt-coins[k], num_coins+1);
		//cout << "Result: " << p << endl;
		if(p < f){
			f = p;
		}
	}
	//possible[orig] = f;
	return f;
}

int main(){
	scanf("%i", &num);
	coins = new int[num];
	for(int i = 0; i < num; ++i){
		scanf("%i", &coins[i]);
	}
	possible = new int[coins[num-1] + coins[num-2]];
	for(int i = 0; i < coins[num-1] + coins[num-2]; ++i){
		possible[i] = 37000;
	}
	for(int i = 2; i < coins[num-1] + coins[num-2]; ++i){
		//cout << "I: " << i << endl;
		int amt = i;
		int greedy_coins = 0;
		int pos = num-1;
		while(amt > 0){
			if(coins[pos] > amt){
				--pos;
				continue;
			}
			amt -= coins[pos];
			++greedy_coins;
		}
		//cout << i << " " << greedy_coins << endl;
		for(int k = num-1; k >= 0; --k){
			//cout << "K: " << k << endl;
			int temp = foo(k, i, i-coins[k], 1);
			//cout << "Foo Result: " << temp << endl;
			if(temp < greedy_coins){
				cout << "non-canonical" << endl;
				//for(int i = 0; i < coins[num-1] + coins[num-2]; ++i){
				//	cout << possible[i] << " ";
				//}
				//cout << endl;
				return 0;
			}
		}
	}
	cout << "canonical" << endl;
	//for(int i = 0; i < coins[num-1] + coins[num-2]; ++i){
	//				cout << possible[i] << " ";
	//			}
	//			cout << endl;
	return 0;
}