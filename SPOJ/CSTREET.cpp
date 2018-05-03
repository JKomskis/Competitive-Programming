//http://www.spoj.com/problems/CSTREET/
#include <iostream>
#include <queue>
#include <vector>
#include <algorithm>

struct Edge{
	int source;
	int destination;
	int length;
	Edge(int s = 0, int d = 0, int l = 0):source(s), destination(d), length(l){}
	friend bool operator<(Edge const &lhs, Edge const &rhs){
		return lhs.length < rhs.length;
	}
	friend bool operator>(Edge const &lhs, Edge const &rhs){
		return lhs.length > rhs.length;
	}
};

//array of representatives
    static int* parent;
	
    //x is a position in the representative array associated with the x-th item in the universe
    int find(int x){
        //if the representative of the item we are looking for is the item itself, return that representative
        if(x == parent[x]){
            return x;
        }
        //otherwise look up the representative of the representative of the item we were looking for originally recursively
        return ( parent[x] = find(parent[x]) );
    }
 
    void union_pair(int x, int y){
        //find representative of x-th item
        int repX = find(x);
 
        //find representative of the y-th item
        int repY = find(y);
 
        //set the representative of repX to yRep
        parent[repX] = repY;
    }
 
    void makeSets(int N){
        parent = new int[N];
        for(int item = 0; item < N; item++){
            parent[item] = item;
        }
    }
 
int main(){
	int cases = 0;
	std::cin >> cases;
	for(int curr_case = 1; curr_case <= cases; ++curr_case){
		int price = 0;
		int total_length = 0;
		std::cin >> price;
		int buildings = 0;
		std::cin >> buildings;
		makeSets(buildings+1);
		int streets = 0;
		std::cin >> streets;
		std::priority_queue<Edge, std::vector<Edge>, std::greater<Edge>> street_vector;
		for(int street = 1; street <= streets; ++street){
			int source, destination, length;
			std::cin >> source >> destination >> length;
			street_vector.push(Edge(source, destination, length));
		}
		//std::sort(street_vector.begin(), street_vector.end());
		while(!street_vector.empty()){
			Edge const &edge = street_vector.top();
			if(find(edge.source) != find(edge.destination) ){
				union_pair(edge.source, edge.destination);
				total_length += edge.length;
			}
			//std::cout << edge.length << std::endl;
			street_vector.pop();
		}
		std::cout << total_length * price << std::endl;
	}
 
        //makeSets(N);
 

}