#include <bits/stdc++.h>

using namespace std;

struct node {
	vector<string> names;
	node *lower, *middle, *upper;
	node() : names(), lower(nullptr), middle(nullptr), upper(nullptr){}
};

void traverse(node *curr) {
	if(curr == nullptr) return;
	// push names to bottom most middle child, since importance is the same
	if(curr->middle != nullptr) {
		node *child = curr->middle;
		while(child->middle != nullptr) {
			child = child->middle;
		}
		
		child->names.insert(child->names.end(), curr->names.begin(), curr->names.end());
		curr->names.clear();
	}
	
	sort(curr->names.begin(), curr->names.end());
	for(string name: curr->names) {
		cout << name << endl;
	}
	
	traverse(curr->upper);
	traverse(curr->middle);
	traverse(curr->lower);
}

node* get_child(node *&ptr_ref) {
	if(ptr_ref == nullptr) {
		ptr_ref = new node();
	}
	return ptr_ref;
}

node* get_next(node *curr, char this_class) {
	if(this_class == 'l') {
		return get_child(curr->lower);
	} else if(this_class == 'm') {
		return get_child(curr->middle);
	} else if(this_class == 'u') {
		return get_child(curr->upper);
	}
}

int main() {
	ios_base::sync_with_stdio(0);
	cin.tie(0);
	int cases;
	cin >> cases;
	while(cases --> 0) {
		int num_people;
		cin >> num_people;
		
		node *root = new node();
		for(int i = 0; i < num_people; ++i) {
			string name;
			cin >> name;
			name.pop_back();
			
			string classes;
			cin >> classes;
			node *curr = root;
			int parts = 0;
			for(int pos = classes.length()-1; pos > 0; --pos) {
				if(classes[pos] == '-') {
					curr = get_next(curr, classes[pos+1]);
					++parts;
				}
			}
			curr = get_next(curr, classes[0]);
			++parts;
			for(; parts <= 10; ++parts) {
				curr = get_next(curr, 'm');
			}
			curr->names.push_back(name);
			//get rid of the word "class"
			cin >> name;
		}
		
		traverse(root);
		cout << "==============================" << endl;
	}
}