//http://www.spoj.com/problems/STPAR/
#include <iostream>
#include <stack>

/*Prints yes for each test case iff the numbers can be rearranged in order
  and no otherwise*/
int main(){
	int num_cars = 0;
	//loop until the input number of cars is 0
	while(std::cin >> num_cars && num_cars != 0){
		//create a new stack
		std::stack<int> *side_street = new std::stack<int>;
		//curr is the next car we need to rearrange the cars in order
		int curr = 1;
		int next = 0;
		for(int i = 0; i < num_cars; ++i){
			//get the next car
			std::cin >> next;
			//if the next car is the one we want, increment the number of the next car we want
			if (next == curr){
				++curr;
				//loop until the stack is empty or the next car we want is not at the top
				while( !side_street->empty() && curr == side_street->top() ){
					//remove the car and increment the number of the next car we want
					side_street->pop();
					++curr;
				}
			}
			//if the next car is not the one we wanted, the only thing we can do with it
			//is push it on the stack
			else
				side_street->push(next);
		}
		//after processing all the cars, if the stack is not empty, then it must not have
		//been possible to rearrange the cars
		//so if the side street is not empty, print no
		if( !side_street->empty() )
			std::cout << "no" << std::endl;
		//otherwise, print yes
		else
			std::cout << "yes" << std::endl;
		//delete the side street for the next test case
		delete side_street;
	}
	return 0;
}