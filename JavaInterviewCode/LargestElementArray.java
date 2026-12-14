package java_code;

public class LargestElementArray {

	public static void main(String[] args) {
		int[] arr = {10, 30, 8, 25, 16};
        int max = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println(max);

	}

}
