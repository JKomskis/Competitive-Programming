// C program for implementation of Bubble sort
#include <stdio.h>
#include <iostream>
#include <vector>
 
void swap(int *xp, int *yp)
{
    int temp = *xp;
    *xp = *yp;
    *yp = temp;
}
 
// A function to implement bubble sort
int bubbleSort(std::vector<int> &arr, int n)
{
	int numSwaps = 0;
   int i, j;
   for (i = 0; i < n-1; i++)      
 
       // Last i elements are already in place   
       for (j = 0; j < n-i-1; j++) 
           if (arr[j] > arr[j+1]){
              swap(&arr[j], &arr[j+1]);
			  ++numSwaps;
		   }
	return numSwaps;
}
 
/* Function to print an array */
/*void printArray(int arr[], int size)
{
    int i;
    for (i=0; i < size; i++)
        printf("%d ", arr[i]);
    printf("n");
}*/
 
// Driver program to test above functions
int main()
{
    std::vector<int> arr;
	
	for(int i = 1; i <=200; ++i){
		int curr = 0;
		std::cin >> curr;
		arr.push_back(curr);
	}
    int n = arr.size();
    std::cout << bubbleSort(arr, n) <<std::endl;
    printf("Sorted array: \n");
    //printArray(arr, n);
    return 0;
}