#include <iostream>
#include <vector>

int getListHead() {

}

int main() {
    int n;
    std::cin >> n;

    int previousNum[101];
    int nextNum[101];
    std::vector<int> listStarts;
    std::vector<int> listEnds;
    for(int i = 1; i <= n; ++i) {
        std::cin >> previousNum[i] >> nextNum[i];
        if(previousNum[i] == 0)
        {
            listStarts.push_back(i);
        }
        if(nextNum[i] == 0)
        {
            listEnds.push_back(i);
        }
    }

    while(listStarts.size() > 1 && listEnds.size() > 1) {
        int listStart = listStarts.back();
        listStarts.pop_back();
        int listEnd = listEnds.back();
        int temp = listStart;
        while(nextNum[temp] != 0) {
            temp = nextNum[temp];
        }
        if(temp == listEnd) {
            listEnd = listEnds[listEnds.size()-2];
            listEnds.erase(listEnds.begin()+listEnds.size()-2);
        } else {
            listEnds.pop_back();
        }
        nextNum[listEnd] = listStart;
        previousNum[listStart] = listEnd;
    }

        for(int i = 1; i <= n; ++i) {
        std::cout << previousNum[i] << " " << nextNum[i] << "\n";
    }
}