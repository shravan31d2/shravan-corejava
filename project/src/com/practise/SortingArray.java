package com.practise;

public class SortingArray {

	public static void main(String[] args) {
		int[] num= {69,41,14,64,88};
		 for (int i=0;i<num.length;i++) {
			 int min=i;
			 for (int j=i+1;j<num.length;j++) {
				 if(num[j]<num[min]) {
					 min=j;
				 }
			 }
			 int temp=num[i];
			 num[i]=num[min];
			 num[min]=temp;
		 }
		 System.out.println("Sorted array");
		 for(int i=0;i<num.length;i++) {
			 System.out.println(num[i]);
		 }
		
		
	}

}
