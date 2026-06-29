package Array;

public class ProductofEvenindexElements {
	 public static void main(String[] args) {
	        int[] arr = {10, 20, 30, 40, 50, 60};

	        int product = 1;

	        for (int i = 0; i < arr.length; i += 2) {
	            product *= arr[i];
	        }

	        System.out.println("Product of even-indexed elements = " + product);
	    }
	}

