package linearserachalgo;

public class SearchInrange {


		 public static void main(String[] args) {
	         int[] nums = {18, 12, -7, 3, 14, 28};
	         int target = 3;
	         int ans = linearSearch(nums, target, 1, 4); // Search from index 1 (12) to 4 (14)
	         System.out.println("Target " + target + " found in range at index: " + ans); // Output: 3
	     }
	static int linearSearch(int [] arr,int target,int start,int  end) {
		if(arr.length==0|| start <0 ||	end>=arr.length ||start>end) {
			return-1;
		}
		
		//run a for loop 
		for(int index =start ;index <=	end;index++) {
			if(arr[index]==target) {
				return index;
			}
		}
		return -1;
	}
}

