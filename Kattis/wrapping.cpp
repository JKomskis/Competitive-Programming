#include <bits/stdc++.h>
using namespace std;

#define EPS 0.0000001;
#define PI  3.14159265358979323846

struct point {
	double x, y;
	point(): x(0), y(0) {}
	point(double x, double y): x(x), y(y) {}
};

auto dist(auto a, auto b) {
	return sqrt((b.x-a.x)*(b.x-a.x) + (b.y-a.y)*(b.y-a.y));
}

auto toVec(auto a, auto b) {
	return point(b.x - a.x, b.y - a.y);
}

auto cross(auto u, auto v) {
	return u.x * v.y - u.y * v.x;
}

// use >= 0 to allow colinear points
auto ccw(auto p, auto q, auto r) {
	return cross(toVec(p, q), toVec(p, r)) >= 0;
}

auto collinear(auto p, auto q, auto r) {
	return fabs(cross(toVec(p, q), toVec(p, r))) < EPS;
}

auto pivot = point(0, 0);
bool angleCmp(const point &a, const point &b) {
	if(collinear(pivot, a, b))
		return dist(pivot, a) < dist(pivot, b);
	auto d1x = a.x - pivot.x, d1y = a.y - pivot.y;
	auto d2x = b.x - pivot.x, d2y = b.y - pivot.y;
	return (atan2(d1y, d1x) - atan2(d2y, d2x)) < 0;
}

auto convex_hull(auto points) {
	if(points.size() <= 3) {
		return points;
	}
	
	auto p0 = 0;
	for(auto i = 1; i < points.size(); ++i) {
		if(points[i].y < points[p0].y || (points[i].y == points[p0].y && points[i].x > points[p0].x)) {
			p0 = i;
		}
	}
	
	point temp = points[0];
	points[0] = points[p0];
	points[p0] = temp;
	
	pivot = points[0];
	sort(++points.begin(), points.end(), angleCmp);

	vector<point> stack;
	stack.push_back(points[points.size()-1]);
	stack.push_back(points[0]);
	stack.push_back(points[1]);
	
	
	auto i = 2;
	while(i < points.size()) {
		auto j = stack.size()-1;
		if(ccw(stack[j-1], stack[j], points[i]))
			stack.push_back(points[i++]);
		else
			stack.pop_back();
	}
	return stack;
}

auto shoelace(auto points) {
	auto leftSum = 0.0;
	auto rightSum = 0.0;
 
	for (auto i = 0; i < points.size(); ++i) {
		auto j = (i + 1) % points.size();
		leftSum  += points[i].x * points[j].y;
		rightSum += points[j].x * points[i].y;
	}
 
	return 0.5 * abs(leftSum - rightSum);
}

int main() {
	ios_base::sync_with_stdio(0);
	cin.tie(0);
	
	auto cases = 0;
	cin >> cases;
	while(cases--) {
		pivot = point(0, 0);
		auto boards = 0;
		cin >> boards;
		
		auto points = vector<point>{};
		auto boardArea = 0.0;
		while(boards--) {
			auto x = 0.0, y = 0.0, w = 0.0, h = 0.0, v = 0.0;
			cin >> x >> y >> w >> h >> v;
			v *= PI/180.0;
			
			auto dx = vector<int>{-1, -1, 1, 1};
			auto dy = vector<int>{-1, 1, -1, 1};
			//cout << "rect\n";
			for(int d = 0; d < dx.size(); ++d) {
				auto Ox = dx[d]*w/2, Oy = dy[d]*h/2;
				auto Rx = x + (Ox  * cos(v)) - (Oy * sin(v));
				auto Ry = y + (Ox  * sin(v)) + (Oy * cos(v));
				points.emplace_back(Rx, Ry);
				//cout << Rx << " " << Ry << "\n";
			}
			
			boardArea += w*h;
		}
		
		auto hull = convex_hull(points);
		/*cout << "hull\n";
		for_each(begin(hull), end(hull), [](const auto &p) {
			cout << p.x << " " << p.y << "\n";
		});*/
		auto area = shoelace(hull);
		auto ans = (boardArea / area * 100);
		long long print = (long long)((ans*10) + .50001);
		cout << fixed << setprecision(1) << (long double)(print)/10 << " %\n";
		
	}
}