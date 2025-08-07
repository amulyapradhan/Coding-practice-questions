package com.indo.test;

import java.util.Arrays;

public class MovingZeroesRightEndSide {

	public static void main(String[] args) {
		int[] arr= {0,0,3,0,0,6,7,0};
		movingZeroes(arr);
        System.out.println(Arrays.toString(arr));
	}

	private static void movingZeroes(int[] arr) {
		int size=arr.length;
		if(size==0 || size==1) {
			return;
		}
		int nz=0, z=0;
		while(nz<size) {
			if(arr[nz]!=0) {
				int temp=arr[nz];
				arr[nz]=arr[z];
				arr[z]=temp;
				nz++;
				z++;
			}
			else {
				nz++;
			}
		}
		
	}

}
