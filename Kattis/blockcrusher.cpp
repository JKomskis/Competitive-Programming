#include <iostream>
#include <vector>
#include <queue>

static int dx[] = {-1, -1, -1, 0, 0, 1, 1, 1};
static int dy[] = {-1, 0, 1, -1, 1, -1, 0, 1};

struct vertex {
	int x, y, dist;
	std::pair<int, int> parent;
	vertex(int x, int y, int dist, std::pair<int, int> parent): x(x), y(y), dist(dist), parent(parent) {}
};

struct vectex_compare {
	bool operator()(const vertex &a, const vertex &b) {
		return a.dist > b.dist;
	}
};

int main() {

	for(;;) {
		int h, w;
		scanf("%d %d", &h, &w);
		if(h == 0 && w == 0) {
			break;
		}
		
		int block[20][60];
		for(int r = 0; r < h; ++r) {
			for(int c = 0; c < w; ++c) {
				char ch;
				scanf(" %c", &ch);
				block[r][c] = ch - '0';
			}
		}
		
		int dist[20][60];
		for(int r = 0; r < h; ++r) {
			for(int c = 0; c < w; ++c) {
				dist[r][c] = 1<<31;
			}
		}
		bool visited[20][60] = {};
		std::pair<int, int> parent[20][60] = {};
		
		std::priority_queue<vertex, std::vector<vertex>, vectex_compare> pq;
		for(int c = 0; c < w; ++c) {
			vertex v(0, c, block[0][c], std::make_pair(0, c));
			pq.push(v);
			//visited[0][c] = true;
		}
		
		int end_col = 0;
		while(!pq.empty()) {
			vertex curr = pq.top();
			pq.pop();
			
			if(visited[curr.x][curr.y]) continue;
			//std::cout << "curr " << curr.x << " " << curr.y << " " << curr.dist << std::endl;
			
			visited[curr.x][curr.y] = true;
			dist[curr.x][curr.y] = curr.dist;
			parent[curr.x][curr.y] = curr.parent;
			
			if(curr.x == h-1) {
				end_col = curr.y;
				break;
			}
			
			for(int p = 0; p < 8; ++p) {
				int new_x = curr.x+dx[p];
				int new_y = curr.y+dy[p];
				if(new_x >= 0 && new_x < h && new_y >= 0 && new_y < w && !visited[new_x][new_y]) {
					vertex new_v(new_x, new_y, curr.dist+block[new_x][new_y], std::make_pair(curr.x, curr.y));
					//std::cout << "new " << new_v.x << " " << new_v.y << " " << new_v.dist << std::endl;
					pq.push(new_v);
				}
				
			}
		}
		
		std::pair<int, int> this_parent = parent[h-1][end_col];
		block[h-1][end_col] = 0;
		while(this_parent != parent[this_parent.first][this_parent.second]) {
			//std::cout << this_parent.first << " " << this_parent.second << std::endl;
			block[this_parent.first][this_parent.second] = 0;
			this_parent = parent[this_parent.first][this_parent.second];
		}
		block[this_parent.first][this_parent.second] = 0;
		
		for(int r = 0; r < h; ++r) {
			for(int c = 0; c < w; ++c) {
				if(block[r][c] == 0) {
					std::cout << ' ';
				} else {
					std::cout << block[r][c];
				}
			}
			std::cout << std::endl;
		}
		std::cout << std::endl;
	}
}
