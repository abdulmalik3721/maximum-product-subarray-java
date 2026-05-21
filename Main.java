import java.util.Scanner;
import java.util.Arrays;
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.err.println("Enter the size of the array: ");
        int size = sc.nextInt();

        int[] nums = new int[size];
        System.out.println("Enter " + size + " elements in array: ");

        for(int i=0;i<nums.length;i++){
            nums[i]=sc.nextInt();
        }

        System.out.println("this is the array : " + Arrays.toString(nums));

        Product product = new Product();
        int result=product.maxProduct(nums);
        System.out.println("result: " + result);
    }
    
}
