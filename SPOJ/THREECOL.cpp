//http://www.spoj.com/problems/THREECOL/
#include <iostream>
#include <cstring>

size_t get_left_child(char* tree, size_t root, size_t size){
	//if the root is out of bounds, return an out of bounds answer
	if(root >= size) return size;
	
	//if the root has no children, return an out of bounds answer
	if(tree[root] == '0') return size;
	
	//the left child is always just after the root
	else return root+1;
}

size_t get_right_child(char *tree, size_t root, size_t size){
	//if the root is out of bounds, return an out of bounds answer
	if(root >= size) return size;
	
	//if the tree does not have two children, it cannot have a right child
	//so return an out of bounds answers
	if(tree[root] != '2') return size+10;
	
	//get the left child, and start traversing the tree forward, if the element
	//in the tree is 1 or 2, add that number to the distance we must travel
	//once the distance is 0, we have reached the right child
	size_t left_child = get_left_child(tree, root, size);
	size_t right_child = left_child;
	for(size_t dist = 1; dist != 0; --dist, ++right_child){
		if(tree[right_child] == '1'){
			++dist;
		} else if (tree[right_child] == '2'){
			dist += 2;
		}
	}
	
	//if the child out of the bounds of the array, return an out of bounds answer
	//this line is kind of redundant, but the size+10 is useful for debugging
	return (right_child >= size) ? size+10 : right_child;	
}

//decrements the passed in color by one, wrapping around from 0 to 2 if necessary
size_t get_prev_color(size_t color){
	if(color == 0) return 2;
	return color-1;
}

//increments the passed in color by one, wrapping around from 2 to 0 if necessary
size_t get_next_color(size_t color){
	if(color == 2) return 0;
	return color+1;
}

//comparison function used to find the max number of green vertices
bool max_compare(int a, int b){
	return a > b;
}

//comparison function used to find the min number of green vertices
bool min_compare(int a, int b){
	return a < b;
}

int green(char* tree, size_t size, bool (*compare)(int, int)){
	//create the dp array to hold computed values
	//it will have one row for each of the three colors, and one column for each node
	// 0 - red
	// 1 - green
	// 2 - blue
	unsigned int **dp = new unsigned int*[3];
	for(size_t i = 0; i < 3; ++i)
		dp[i] = new unsigned int[size];
	
	//start at the end of the tree and work upwards to the root
	for(size_t node = size-1; node != (size_t)(-1); --node){
		//loop through every color option for a node before going to the next node
		for(size_t color = 0; color < 3; ++color){
			//if the node has no children
			if(tree[node] == '0'){
				//if we are to color the root node green, set the number of green nodes to one
				//and 0 otherwise
				dp[color][node] = (color == 1) ? 1 : 0;
			}
			//if the tree has one child
			else if(tree[node] == '1'){
				//get the left child
				size_t left_child = get_left_child(tree, node, size);
				
				//our two options are to color the left child either of the two colors
				//the root node is not going to be colored
				//we have already calculated these values, since we are traversing the array
				//back to front
				unsigned int option1 = dp[get_next_color(color)][left_child];
				unsigned int option2 = dp[get_prev_color(color)][left_child];
				
				//compare the two options and take the optimal one
				unsigned int optimal = (compare(option1, option2)) ? option1 : option2;
				
				//if we are to color root node green, set the number of green nodes to one plus the optimal choice
				//or just the optimal choice otherwise
				dp[color][node] = (color == 1) ? 1+optimal : optimal;
			//if the tree has one child
			} else {//tree[node] == '2'
				//get the left and right children
				size_t left_child = get_left_child(tree, node, size);
				size_t right_child = get_right_child(tree, node, size);
				
				//our two options are to color the left child and right child each one of the colors
				//that the root node is not going to be colored
				//we have already calculated these values, since we are traversing the array
				//back to front
				unsigned int option1 = dp[get_next_color(color)][left_child] + dp[get_prev_color(color)][right_child];
				unsigned int option2 = dp[get_prev_color(color)][left_child] + dp[get_next_color(color)][right_child];
				
				//compare the two options and take the optimal one
				unsigned int optimal = (compare(option1, option2)) ? option1 : option2;
				
				//if we are to color root node green, set the number of green nodes to one plus the optimal choice
				//or just the optimal choice otherwise
				dp[color][node] = (color == 1) ? 1+optimal : optimal;
			}
		}
	}
	
	//once we finishing filling out the array, we have three options: we can color the root
	//red, green, and blue
	//compare the three options and save the optimal one
	unsigned int optimal = dp[0][0];
	optimal = (compare(dp[1][0], optimal)) ? dp[1][0] : optimal;
	optimal = (compare(dp[2][0], optimal)) ? dp[2][0] : optimal;
	
	//delete the dp array and return the optimal value
	delete[] dp;
	return optimal;
}

int main(){
	int cases = 0;
	std::cin >> cases;
	
	//make a cstring of 10001 characters to hold up to 10000 characters plus the null terminator
	char *tree = new char[10001];
	
	for(; cases > 0; --cases){
		std::cin >> tree;
		size_t size = strlen(tree);
		
		//compute the max and min number of green vertices
		int green_max = green(tree, size, max_compare);
		int green_min = green(tree, size, min_compare);
		std::cout << green_max << " " << green_min << std::endl;
	}
}