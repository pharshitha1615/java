package Array;

public class MaxValue {
	 public static void main(String[] args) {
	        int[] arr = {15, 8, 23, 4, 19};

	        int max = arr[0];

	        for (int i = 1; i < arr.length; i++) {
	            if (arr[i] > max) {
	                max = arr[i];
	            }
	        }

	        System.out.println("Maximum value = " + max);
	    }
	}

