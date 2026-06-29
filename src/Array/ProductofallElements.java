package Array;

public class ProductofallElements {
	public static void main(String[] args) {
        int[] arr = {2, 3, 4, 5};
        int product = 1;

        for (int num : arr) {
            product *= num;
        }

        System.out.println("Product = " + product);
    }
}


