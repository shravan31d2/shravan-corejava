package com.practise;

import java.util.Arrays;

public class Array {

	public static void main(String[] args) {
		int[] arr= {22,45,3,56,3,1,4};
		System.out.println("before sorting");
		System.out.println(Arrays.toString(arr));
		int temp=0;
		
		for(int i=0;i<=arr.length-1;i++) {
			int minIndex=i;
			
			for (int j=i+1;j<arr.length;j++) {
				if (arr[j]<arr[minIndex]) {
					minIndex=j;
				}
			}
			temp=arr[i];
			arr[i]=arr[minIndex];
			arr[minIndex]=temp;
		}
		System.out.println("After sorting");
		System.out.println(Arrays.toString(arr));

	}

}
