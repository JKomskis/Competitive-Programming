#include <bits/stdc++.h>
#include <iostream>
#include <queue>
#include <set>
#include <map>

static int dx[] = {0, 0, -1, 1};
static int dy[] = {-1, 1, 0, 0};

int main() {
	std::ios_base::sync_with_stdio(false);
	std::cin.tie(NULL);
	int rows, cols;
	std::cin >> rows >> cols;
	char map[1001][1001];
	for(int r = 0; r < rows; ++r) {
		std::cin >> map[r];
	}
	
	int this_set[1000][1000] = {};
	int curr_set = 1;
	for(int r = 0; r < rows; ++r) {
		for(int c = 0; c < cols; ++c) {
			if(this_set[r][c] == 0) {
				bool visited[1000][1000] = {};
				std::queue<std::pair<int, int>> queue;
				std::pair<int, int> start = std::make_pair(r, c);
				queue.push(start);
				visited[r][c] = true;
				this_set[r][c] = curr_set;
				while(!queue.empty()) {
					std::pair<int, int> curr = queue.front();
					//std::cout << curr.first << " " << curr.second << std::endl;
					queue.pop();
					for(int p = 0; p < 4; ++p) {
						std::pair<int, int> new_point = std::make_pair(curr.first + dx[p], curr.second + dy[p]);
						if(new_point.first >= 0
							&& new_point.first < rows
							&& new_point.second >= 0
							&& new_point.second < cols
							&& map[curr.first][curr.second] == map[new_point.first][new_point.second]
							&& !visited[new_point.first][new_point.second]) {
							//std::cout << "new point " << new_point.first << " " << new_point.second << std::endl;
							queue.push(new_point);
							visited[new_point.first][new_point.second] = true;
							this_set[new_point.first][new_point.second] = curr_set;
						}
					}
				}
				++curr_set;
			}
		}
	}

	int n;
	std::cin >> n;
	for(int i = 0; i < n; ++i) {
		int r1, c1, r2, c2;
		std::cin >> r1 >> c1 >> r2 >> c2;
		--r1;
		--r2;
		--c1;
		--c2;
		
		if(this_set[r1][c1] == this_set[r2][c2]) {
			if(map[r1][c1] == '0') {
				std::cout << "binary" << std::endl;
			} else {
				std::cout << "decimal" << std::endl;
			}
		} else {
			std::cout << "neither" << std::endl;
		}
	}
}