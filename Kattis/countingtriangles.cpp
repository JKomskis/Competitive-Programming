#include <iostream>
#include <algorithm>

struct line_seg {
	double x1, x2, y1, y2;
};

bool hasIntercept(line_seg a, line_seg b) {
	double ma = (a.y2-a.y1) / (a.x2-a.x1);
	double ba = a.y2 - ma*a.x2;
	
	double mb = (b.y2-b.y1) / (b.x2-b.x1);
	double bb = b.y2 - mb*b.x2;
	
	double delta_m = ma - mb;
	double delta_b = ba - bb;
	
	//std::cout << delta_m << " " << delta_b << std::endl;
	
	double intersect_x = -delta_b / delta_m;
	double intersect_y = ma * intersect_x + ba;
	
	//std::cout << intersect_x << " " << intersect_y << std::endl;
	
	return intersect_x >= std::min(a.x1, a.x2)
			&& intersect_x <= std::max(a.x1, a.x2)
			&& intersect_y >= std::min(a.y1, a.y2)
			&& intersect_y <= std::max(a.y1, a.y2)
			&& intersect_x >= std::min(b.x1, b.x2)
			&& intersect_x <= std::max(b.x1, b.x2)
			&& intersect_y >= std::min(b.y1, b.y2)
			&& intersect_y <= std::max(b.y1, b.y2);
}

int main() {
	line_seg lines[50];
	
	for(;;) {
		int n;
		std::cin >> n;
		if (n == 0) break;
		
		for(int i = 0; i < n; ++i) {
			std::cin >> lines[i].x1 >> lines[i].y1 >> lines[i].x2 >> lines[i].y2;
		}
		
		int triangles = 0;
		for(int a = 0; a < n; ++a) {
			for(int b = a+1; b < n; ++b) {
				for(int c = b+1; c < n; ++c) {
					if(hasIntercept(lines[a], lines[b])
						&& hasIntercept(lines[b], lines[c])
						&& hasIntercept(lines[a], lines[c])) {
						++triangles;
					}
				}
			}
		}
		std::cout << triangles << std::endl;
	}
}