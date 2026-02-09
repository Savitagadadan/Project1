package Practicequestions;

import java.util.Arrays;

public class Duplicateinarray {

	public static void main(String[] args)
	{
		
		 int[] arr = {2,1, 4, 5, 2, 7, 4, 9,7,1,8,6};

	        // Step 1: Sort the array
	        Arrays.sort(arr);

	        // Step 2: Compare adjacent elements
	        for (int i = 0; i < arr.length - 1; i++) {
	            if (arr[i] == arr[i + 1]) {
	                System.out.println("Duplicate element: " + arr[i]);
	            }
	}

}
}