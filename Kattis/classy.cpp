#include <bits/stdc++.h>

using namespace std;

static int max_depth = 0;

bool sort_pair(const pair<string, deque<string>> &a, const pair<string, deque<string>> &b) {
	return a.first < b.first;
}

void traverse(vector<pair<string, deque<string>>> people, int depth) {
	/*for(pair<string, deque<string>> person: people) {
		cout << person.first << " ";
	}
	cout << depth << endl;*/
	if(depth == max_depth) {
		sort(people.begin(), people.end(), sort_pair);
		for(pair<string, deque<string>> person: people) {
			cout << person.first << endl;
		}
		return;
	}
	
	vector<pair<string, deque<string>>> lower, middle, upper;
	for(pair<string, deque<string>> person: people) {
		string this_class = (depth >= person.second.size()) ? "middle" : person.second[depth];
		//cout << "person " << person.first << " " << depth << this_class << endl;
		if(this_class == "lower") {
			lower.push_back(person);
		} else if(this_class == "middle") {
			middle.push_back(person);
		} else if(this_class == "upper") {
			upper.push_back(person);
		}
	}
	
	traverse(upper, depth+1);
	traverse(middle, depth+1);
	traverse(lower, depth+1);
}

int main() {
	int cases;
	cin >> cases;
	while(cases --> 0) {
		int num_people;
		cin >> num_people;
		
		vector<pair<string, deque<string>>> people;
		for(int i = 0; i < num_people; ++i) {
			string name;
			cin >> name;
			name.pop_back();
			
			string classes;
			cin >> classes;
			deque<string> class_vec;
			int begin = 0, end = classes.find("-");
			while(end != -1) {
				class_vec.push_front(classes.substr(begin, end-begin));
				begin = end+1;
				end = classes.find("-", begin);
			}
			class_vec.push_front(classes.substr(begin));
			max_depth = max(max_depth, (int)class_vec.size());
			
			people.push_back(make_pair(name, class_vec));
			//get rid of the word "class"
			cin >> name;
		}
		
		traverse(people, 0);
		cout << "==============================" << endl;
	}
}