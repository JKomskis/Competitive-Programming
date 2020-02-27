#include <bits/stdc++.h>

using namespace std;

struct reaction {
    vector<long long> input_amounts;
    vector<string> input_chemicals;
    long long output_amount;
    string output_chemical;
};

int main() {
    map<string, reaction> reactions;
    string str;
    long long n;
    while(cin.good()) {
        reaction r;
        bool done = false;
        while(true) {
            cin >> n >> str;
            if(str.back() == ',') {
                str.pop_back();
            } else {
                done = true;
            }
            r.input_amounts.push_back(n);
            r.input_chemicals.push_back(str);
            if(done) break;
        }
        cin >> str >> n >> str;
        r.output_amount = n;
        r.output_chemical = str;
        reactions[str] = r;
    }

    map<string, long long> orig_indegree;
    for(auto &r: reactions) {
        for(string &input: r.second.input_chemicals) {
            ++orig_indegree[input];
        }
    }

    long long fuel_amount_lo = 1;
    long long fuel_amount_hi = 5'000'000;
    while(fuel_amount_hi - fuel_amount_lo > 1) {
        long long mid = fuel_amount_lo + (fuel_amount_hi-fuel_amount_lo)/2;
        cout << fuel_amount_lo << " " << mid << " " << fuel_amount_hi << endl;
        long long ore_amount = 0;
        //cout << fuel_amount << endl;
        auto indegree = orig_indegree;
        map<string, long long> current_chems = {{"FUEL", mid}};
        while(!current_chems.empty()) {
            // cout << "indegree [";
            // for(auto chem: indegree) {
            //     cout << "(" << chem.first << "->" << chem.second << ") ";
            // }
            // cout << "]" << endl;
            // cout << "[";
            // for(auto chem: current_chems) {
            //     cout << "(" << chem.first << "->" << chem.second << ") ";
            // }
            // cout << "]" << endl;
            string to_remove = "";
            for(auto chem: current_chems) {
                if(indegree[chem.first] == 0) {
                    to_remove = chem.first;
                    if(chem.first == "ORE") {
                        ore_amount += chem.second;
                        break;
                    }
                    reaction r = reactions[chem.first];
                    // long long multiplier = 1;
                    // while(chem.second > r.output_amount*multiplier) ++multiplier;
                    long long multiplier = ceil(static_cast<double>(chem.second) / r.output_amount);
                    //cout << chem.first << " " << chem.second << " " << r.output_amount << " " << multiplier;
                    for(long long i = 0; i < r.input_chemicals.size(); ++i) {
                        current_chems[r.input_chemicals[i]] += r.input_amounts[i] * multiplier;
                        --indegree[r.input_chemicals[i]];
                    }
                    break;
                }
            }
            current_chems.erase(to_remove);
        }

        if(ore_amount <= 1'000'000'000'000) {
            fuel_amount_lo = mid;
        } else {
            fuel_amount_hi = mid-1;
        }

    }

    cout << fuel_amount_lo << endl;
}