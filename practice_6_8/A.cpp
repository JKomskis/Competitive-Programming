#include <bits/stdc++.h>

using namespace std;

int main()
{
    int startT, endT, num_buses, transferT[20], rideT[20], interval[20];
    cin >> startT >> endT >> num_buses;

    int currT = 0;
    cin >> currT; // save travel time to first bus stop to current time
    for (int i = 0; i < num_buses; ++i)
    {
        cin >> transferT[i];
    }

    for (int i = 0; i < num_buses; ++i)
    {
        cin >> rideT[i];
    }

    for (int i = 0; i < num_buses; ++i)
    {
        cin >> interval[i];
    }

    for (int i = 0; i < num_buses; ++i)
    {
        // wait for next bus
        int next_bus_time = interval[i] * ceil(static_cast<double>(currT) / interval[i]);
        currT += next_bus_time - currT;

        // ride on bus i
        currT += rideT[i];

        // walk to next bus
        currT += transferT[i];
    }

    //cout << currT;
    cout << (currT <= endT ? "yes" : "no") << endl;
}