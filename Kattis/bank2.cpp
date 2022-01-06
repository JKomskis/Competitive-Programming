#include <bits/stdc++.h>
using namespace std;

struct person
{
    int c, t;
};

int main()
{
    int N, T;
    cin >> N >> T;

    vector<person> people(N);
    for (int i = 0; i < N; ++i)
    {
        person p;
        cin >> p.c >> p.t;
        people[i] = p;
    }

    // sort by decreasing time
    sort(begin(people), end(people), [](const auto &a, const auto &b) {
        return a.t > b.t;
    });

    auto most_money_first = [](const person &a, const person &b) {
        return a.c < b.c;
    };
    priority_queue<person, std::vector<person>, decltype(most_money_first)> consider(most_money_first);

    auto curr_person = begin(people);
    int total = 0;
    while (curr_person != end(people))
    {
        consider.push(*curr_person);
        ++curr_person;
        while (curr_person != end(people) && curr_person->t == prev(curr_person)->t)
        {
            consider.push(*curr_person);
            ++curr_person;
        }
        total += consider.top().c;
        consider.pop();
    }
    cout << total << endl;
}