//#include <iostream>
#include <stdio.h>
using namespace std;

int main(){
	int cases;
	scanf("%i", &cases);
	for(int i = 1; i <= cases; ++i){
		int num;
		scanf("%i", &num);
		//cout << num << endl;
		int last = -1;
		int curr;
		bool done = false;
		for(int j = 1; j <= num; ++j){
			scanf("%i", &curr);
			if(done)
				continue;
			if(last == -1){
				last = curr;
				continue;
			}
			if(curr != last + 1){
				printf("%i\n", j);
				//cout << curr << " " << last << " " << j;
				done = true;
				continue;
			}
			last = curr;
		}
	}
	return 0;
}