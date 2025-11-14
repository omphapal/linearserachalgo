package linearsch;

import java.util.Arrays;

public class LinearSearchExample {

	/**
     * Performs a linear search on an array.
     *
     * @param arr    The array to search in.
     * @param target The value to search for.
     * @return The index of the target if found, otherwise -1.
     */
	public int linerSearch(int[]arr,int target) {
		// Loop through every element in the array
		for(int i=0; i<arr.length; i++) {
			
			// Check if the current element matches the target
			if(arr[i]==target) {
				return i;// Target found, return its index
			}
		}
		// If the loop finishes, the target was not in the array
		return -1;
	}
	// Main method to test the algorithm
	public static void main(String[] args) {
		LinearSearchExample ls=new LinearSearchExample();
		// The array does NOT need to be sorted
		int[] arr= {12,1,7,5,11,13};
		
		System.out.println("Array"+Arrays.toString(arr));
		
		
		// --- Test Case 1: Target found ---
		int target1=5;
		int result1=ls.linerSearch(arr, target1);
		
		if(result1 ==-1) {
			System.out.println("Target "+target1+"not found");
		}else {
			System.out.println("Target "+target1+"Found at index"+result1);
		}
		// --- Test Case 2: Target not found ---
		int target2=99;
		int result2=ls.linerSearch(arr, target2);
		
		if(result2== -1) {
			System.out.println("Target"+target2+"not found");
		}else {
			System.out.println("Target"+target2+"found at index "+result2);
		}
	}
}
