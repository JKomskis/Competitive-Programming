#include <stdio.h>
#include <iostream>
#include <string>
using namespace std;

int get_value(char c){
	if(c == ' '){
		return 0;
	} else {
		return (c - 'a') + 1;
	}
}

char get_letter(int i){
	i %= 27;
	if(i == 0)
		return ' ';
	while(i < 0){
		i +=27;
	}
	return 'a' + (i - 1);
}

void process(string str){
	int last=get_value(str[0]);
	size_t len = str.length();
	int curr_value;
	for(int curr = 1; curr < len; ++curr){
		curr_value = get_value(str[curr]);
		//cout << last << " " << curr_value << endl;
		str[curr] = get_letter( curr_value + last );
		last = get_value(str[curr]);
	}
	printf( "%s\n", str.c_str() );
}

void process2(string str){
	//int last=get_value(str[0]);
	size_t len = str.length();
	//int curr_value;
	for(int curr = len-1; curr > 0; --curr){
		//curr_value = get_value(str[curr]);
		//cout << last << " " << curr_value << endl;
		//cout << get_value(str[curr]) << " " << get_value(str[curr-1]) << endl;
		str[curr] = get_letter( get_value(str[curr]) - get_value(str[curr-1]) );
		//last = get_value(str[curr]);
	}
	printf( "%s\n", str.c_str() );
}

int main(){
	int lines;
	cin >> lines; cin.ignore();
	//char mode;
	//char str[100];
	string str;
	for(int i = 1; i <= lines; ++i){
		getline(cin, str);
		if(str[0] == 'e')
			process(str.substr(2));
		else
			process2(str.substr(2));
	}
	return 0;
}