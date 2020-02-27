#include <bits/stdc++.h>

#define EPS 0.0000001;

struct point {
	double x, y;
	point(): x(0), y(0) {}
	point(double x, double y): x(x), y(y) {}
};

double dist(point a, point b) {
	return sqrt((b.x-a.x)*(b.x-a.x) + (b.y-a.y)*(b.y-a.y));
}

point toVec(point a, point b) {
	return point(b.x - a.x, b.y - a.y);
}

double cross(point u, point v) {
	return u.x * v.y - u.y * v.x;
}

// use >= 0 to allow colinear points
bool ccw(point p, point q, point r) {
	return cross(toVec(p, q), toVec(p, r)) >= 0;
}

bool collinear(point p, point q, point r) {
	return fabs(cross(toVec(p, q), toVec(p, r))) < EPS;
}

point pivot(0, 0);
bool angleCmp(point a, point b) {
	if(collinear(pivot, a, b))
		return dist(pivot, a) < dist(pivot, b);
	double d1x = a.x - pivot.x, d1y = a.y - pivot.y;
	double d2x = b.x - pivot.x, d2y = b.y - pivot.y;
	return (atan2(d1y, d1x) - atan2(d2y, d2x)) < 0;
}

std::vector<point> convex_hull(std::vector<point> points) {
	if(points.size() <= 3) {
		return points;
	}
	
	int p0 = 0;
	for(int i = 1; i < points.size(); ++i) {
		if(points[i].y < points[p0].y || (points[i].y == points[p0].y && points[i].x > points[p0].x)) {
			p0 = i;
		}
	}
	
	point temp = points[0];
	points[0] = points[p0];
	points[p0] = temp;
	
	pivot = points[0];
	sort(++points.begin(), points.end(), angleCmp);

	std::vector<point> stack;
	stack.push_back(points[points.size()-1]);
	stack.push_back(points[0]);
	stack.push_back(points[1]);
	
	
	int i = 2;
	while(i < points.size()) {
		int j = stack.size()-1;
		if(ccw(stack[j-1], stack[j], points[i]))
			stack.push_back(points[i++]);
		else
			stack.pop_back();
	}
	return stack;
}

int main() {
	std::cout << std::fixed << std::showpoint << std::setprecision(6);
	std::string input;
	while(getline(std::cin, input)) {
		std::stringstream ss(input);
		
		std::vector<point> points;
		point p;
		while(ss >> p.x >> p.y) {
			points.push_back(p);
		}
		
		std::vector<point> hull = convex_hull(points);
		/*std::cout << "hull ";
		for(int i = 0; i < hull.size(); ++i) {
			std::cout << "(" << hull[i].x << ", " << hull[i].y << ") ";
		}
		std::cout << std::endl;*/
		
		double s = 0;
		for(int i = 0; i < hull.size()-1; ++i) {
			s += dist(hull[i], hull[i+1]);
		}
		s += dist(hull[hull.size()-1], hull[0]);
		
		double score = 100 * points.size() / (1 + s);
		std::cout << score << std::endl;
	}
}
