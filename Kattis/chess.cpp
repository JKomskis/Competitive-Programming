#include <bits/stdc++.h>
using namespace std;

int main() {
	ios_base::sync_with_stdio(0);
	cin.tie(0);

	auto cases = 0;
	cin >> cases;
	while(cases-- > 0) {
		auto startCol = '\0', endCol = '\0';
		auto startRow = 0, endRow = 0;
		
		cin >> startCol >> startRow >> endCol >> endRow;
		
		auto startCode = (startCol-'A')+1 + startRow;
		auto endCode = (endCol-'A')+1 + endRow;
		
		if(startCode % 2 != endCode % 2) {
			cout << "Impossible\n";
		} else if(startRow == endRow && startCol == endCol) {
			cout << "0 " << startCol  << " " << startRow << "\n";
		} else if(startCode == endCode) {
			cout << "1 " << startCol << " " << startRow << " " << endCol << " " << endRow << "\n";
		} else{
			auto midCol = '\0';
			auto midRow = 0;
			if(startCode < endCode) {
				auto dist = (endCode - startCode) / 2;
				midCol = startCol + dist;
				midRow = startRow + dist;
				
				if(midCol > 'H' || midRow > 8) {
					midCol = endCol - dist;
					midRow = endRow - dist;
				}
			} else {
				auto dist = (startCode - endCode) / 2;
				midCol = startCol - dist;
				midRow = startRow - dist;
				
				if(midCol < 'A' || midRow < 1) {
					midCol = endCol + dist;
					midRow = endRow + dist;
				}
			}
			
			if(midCol == endCol && midRow == endRow) {
				cout << "1 " << startCol << " " << startRow << " " << endCol << " " << endRow << "\n";
			} else {
				cout << "2 " << startCol << " " << startRow << " " << midCol << " " << midRow << " " << endCol << " " << endRow << "\n";
			}
		}
	}
}