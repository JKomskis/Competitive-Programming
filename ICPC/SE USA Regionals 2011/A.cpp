#include <bits/stdc++.h>
#define PI 3.14159265358979323846
#define INF 20000000000

using namespace std;

struct segment {
    char dir;
    double length;
};

double curve_dist(segment s, int lane, int M) {
    if(s.dir == 'L') {
        return PI / 2 * (s.length + (lane*10) + 5);
    } else {
        return PI / 2 * (s.length + ((M-1-lane)*10) + 5);
    }
}

double straight_dist(segment &s, int start_lane, int end_lane) {
    double lane_diff = abs(start_lane - end_lane) * 10;
    return sqrt(s.length*s.length + lane_diff*lane_diff);
}

int main() {
    int N, M;
    cin >> N >> M;
    static double dp[10][1000];
    while(!(N == 0 && M == 0)) {
        memset(dp, 0, sizeof(dp[0][0]) * 10 * 1000);
        vector<segment> road;
        char dir;
        double dist;
        for(int n = 0; n < N; ++n) {
            cin >> dir >> dist;
            road.push_back({dir, dist});
        }

        for(int m = 0; m < M; ++m) {
            if(road[0].dir == 'S') {
                dp[m][0] += straight_dist(road[0], m, m);
            } else {
                dp[m][0] += curve_dist(road[0], m, M);
            }
        }

        for(int n = 1; n < N; ++n) {
            for(int m = 0; m < M; ++m) {
                if(road[n].dir == 'S') {
                    int lane_lower_bound = max(0, m-(int)(road[n].length)/100);
                    int lane_upper_bound = min(M-1, m+(int)(road[n].length)/100);

                    dp[m][n] = INF;
                    for(int lane = lane_lower_bound; lane <= lane_upper_bound; ++lane) {
                        dp[m][n] = min(dp[m][n], dp[lane][n-1] + straight_dist(road[n], m, lane));
                    }
                } else {
                    dp[m][n] = dp[m][n-1] + curve_dist(road[n], m, M);
                }
            }
        }

        for(int m = 0; m < M; ++m) {
            for(int n = 0; n < N; ++n) {
                cout << dp[m][n] << " "; 
            }
            cout << endl;
        }

        double ans = dp[0][N-1];
        for(int m = 1; m < M; ++m) {
            ans = min(ans, dp[m][N-1]);
        }
        printf("%.2f\n", ans);

        cin >> N >> M;
    }
}