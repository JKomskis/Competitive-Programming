#include <bits/stdc++.h>

using namespace std;

struct reaction {
    vector<int> input_amounts;
    vector<string> input_chemicals;
    int output_amount;
    string output_chemical;
};

int main() {
    map<string, reaction> reactions;
    string str;
    int n;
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

    map<string, int> indegree;
    for(auto &r: reactions) {
        for(string &input: r.second.input_chemicals) {
            ++indegree[input];
        }
    }

    int ore_amount = 0;
    map<string, int> current_chems = {{"FUEL", 1}};
    while(!current_chems.empty()) {
        cout << "indegree [";
        for(auto chem: indegree) {
            cout << "(" << chem.first << "->" << chem.second << ") ";
        }
        cout << "]" << endl;
        cout << "[";
        for(auto chem: current_chems) {
            cout << "(" << chem.first << "->" << chem.second << ") ";
        }
        cout << "]" << endl;
        string to_remove = "";
        for(auto chem: current_chems) {
            if(indegree[chem.first] == 0) {
                to_remove = chem.first;
                if(chem.first == "ORE") {
                    ore_amount += chem.second;
                    break;
                }
                reaction r = reactions[chem.first];
                // int multiplier = 1;
                // while(chem.second > r.output_amount*multiplier) ++multiplier;
                int multiplier = ceil(static_cast<double>(chem.second) / r.output_amount);
                //cout << chem.first << " " << chem.second << " " << r.output_amount << " " << multiplier;
                for(int i = 0; i < r.input_chemicals.size(); ++i) {
                    current_chems[r.input_chemicals[i]] += r.input_amounts[i] * multiplier;
                    --indegree[r.input_chemicals[i]];
                }
                break;
            }
        }
        current_chems.erase(to_remove);
    }

    cout << ore_amount << endl;
}