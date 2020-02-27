#include <bits/stdc++.h>
using namespace std;

int find(int parents[], int i) {
    if (parents[i] != i) 
        parents[i] = find(parents, parents[i]); 
  
    return parents[i]; 
} 

void Union(int parents[], int x, int y) 
{ 
    int xroot = find(parents, x); 
    int yroot = find(parents, y);
	
	parents[xroot] = yroot;
}

int main() {
	int n, m, ans = 0;
	cin >> n >> m;
	
	bool used[101] = {};
	int parents[101];
	for(int i = 1; i <= m; ++i) {
		parents[i] = i;
	}
	
	for(int i = 0; i < n; ++i) {
		int num_lang;
		cin >> num_lang;
		
		if(num_lang == 0) {
			++ans;
		} else {
			int first_lang, curr_lang;
			cin >> first_lang;
			used[first_lang] = true;
			for(int l = 1; l < num_lang; ++l) {
				cin >> curr_lang;
				used[curr_lang] = true;
				Union(parents, curr_lang, first_lang);
			}
		}
	}
	
	int first_lang = 1;
	while(first_lang <= m && !used[first_lang]) ++first_lang;
	if(first_lang <= m) {
		int first_parent = find(parents, first_lang);
		for(int i = 1; i <= m; ++i) {
			if(used[i] && find(parents, i) != first_parent) {
				Union(parents, i, first_lang);
				++ans;
			}
		}
	}
	
	cout << ans << endl;
}