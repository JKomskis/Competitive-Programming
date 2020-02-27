#include <stdio.h>
#include <string>
using namespace std;

bool go(string *ins_set, int num_ins, int tarX, int tarY, int num){
	int currX = 0, currY = 0;
	int facing = 0; //0 - north, 1 - east, 2 - south, 3 - west
	int i = 0;
	for( ; i < num_ins; ++i){
		if(ins_set[i] == "Forward"){
			switch (facing){
				case 0:
					++currY;
					break;
				case 1:
					++currX;
					break;
				case 2:
					--currY;
					break;
				case 3:
					--currX;
					break;
			}
		} else if(ins_set[i] == "Right"){
			facing = ( (facing == 3) ? 0 : facing+1 );
		}  else if(ins_set[i] == "Left"){
			facing = ( (facing == 0) ? 3 : facing-1 );
		}
	}
	if(currX == tarX && currY == tarY){
		printf("%i %s\n", num, ins_set[num-1].c_str());
		return true;
	}
	return false;
}

int main(){
	int tarX, tarY, num_ins;
	scanf("%i", &tarX);
	scanf("%i", &tarY);
	scanf("%i", &num_ins);
	string *ins_set = new string[num_ins];
	char str[30];
	for(int i = 0; i < num_ins; ++i){
		scanf("%s", str);
		ins_set[i] = str;
		//cin >> ins_set[i];
	}
	for(int i = 0; i < num_ins; ++i){
		if(ins_set[i] == "Forward"){
			ins_set[i] = "Right";
			if( go(ins_set, num_ins, tarX, tarY, i+1) ) return 0;
			ins_set[i] = "Left";
			if( go(ins_set, num_ins, tarX, tarY, i+1) ) return 0;
			ins_set[i] = "Forward";
		} else if(ins_set[i] == "Right"){
			ins_set[i] = "Forward";
			if( go(ins_set, num_ins, tarX, tarY, i+1) ) return 0;
			ins_set[i] = "Left";
			if( go(ins_set, num_ins, tarX, tarY, i+1) ) return 0;
			ins_set[i] = "Right";
		} else if(ins_set[i] == "Left"){
			ins_set[i] = "Forward";
			if( go(ins_set, num_ins, tarX, tarY, i+1) ) return 0;
			ins_set[i] = "Right";
			if( go(ins_set, num_ins, tarX, tarY, i+1) ) return 0;
			ins_set[i] = "Left";
		}
	}
	return 0;
}