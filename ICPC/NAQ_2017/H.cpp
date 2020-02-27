#include <stdio.h>
#include <math.h>
#include <iostream>
#include <iomanip>
using namespace std;

static int *posX, *posY, *posT;

long double dist(int X1, int Y1, int X2, int Y2){
	long double deltaX = X2-X1;
	long double deltaY = Y2-Y1;
	return sqrt( deltaX*deltaX + deltaY*deltaY);
}

int main(){
	int num_pos;
	long double a_dist = 0;
	long double r_dist = 0;
	scanf("%i", &num_pos);
	int t;
	scanf("%i", &t);
	posX = new int[num_pos];
	posY = new int[num_pos];
	posT = new int[num_pos];
	for(int i = 0; i < num_pos; ++i){
		scanf("%i", &posX[i]);
		scanf("%i", &posY[i]);
		scanf("%i", &posT[i]);
	}
	for(int i = 0; i < num_pos-1; ++i){
		a_dist += dist(posX[i], posY[i], posX[i+1], posY[i+1]);
	}
	//cout <<setprecision(30)<<a_dist << endl;
	int curr_pos = 0;
	int lastX = posX[0], lastY = posY[0];
	for(int i = 0; i < posT[num_pos-1]; i+=t){
		while(! (posT[curr_pos] <= i && posT[curr_pos+1] >= i) ) ++curr_pos;
		//cout << "i " << i << " curr_pos " << curr_pos << endl;
		double X, Y;
		if(curr_pos >= num_pos-1){
			break;
		} else {
			double speedX = (double)(posX[curr_pos+1]-posX[curr_pos]) / (double)(posT[curr_pos+1]-posT[curr_pos]);
			double speedY = (double)(posY[curr_pos+1]-posY[curr_pos]) / (double)(posT[curr_pos+1]-posT[curr_pos]);
			X = posX[curr_pos] + speedX*(i-posT[curr_pos]);
			Y = posY[curr_pos] + speedY*(i-posT[curr_pos]);
		}
		//cout << "X: " << X << " Y: " << Y << endl;
		r_dist += dist(lastX, lastY, X, Y);
		lastX = X;
		lastY = Y;
		//cout << setprecision(30)<<r_dist << endl;
	}
	r_dist += dist(lastX, lastY, posX[num_pos-1], posY[num_pos-1]);
	//cout << setprecision(30)<<r_dist << endl;
	
	double error = ((a_dist-r_dist)/a_dist)*100;
	//if(error<0) error *= -1;
	cout << setprecision(20)<< error << endl;
	return 0;
}