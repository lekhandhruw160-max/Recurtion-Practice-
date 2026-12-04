import java.util.ArrayList;
import java.util.List;

public class day3 {

    public static void main(String args[]) {

        int n = 5;

        int[] nums = new int[n];

        for(int i = 0; i < nums.length; i++){

            nums[i] = i;
            System.out.print(" " + nums[i]);
        }


        System.out.println();

        ArrayList<Integer> result = new ArrayList<>();

        fibonacci(n,2, 0,1,nums, result);

        for(int i = 0; i < nums.length; i++){
            
            System.out.print(" " + nums[i]);
        }

        // lekhan(0);

    }

    // public static void lekhan(int n) {

    //     if(n > 5) {
    //         System.out.println(n);
    //         return;

    //     }
    //     lekhan(n+1);

    //     System.out.println(n);
    // }
    public  static void fibonacci(int n,int x, int i ,int j ,int[] nums,  List<Integer> result) {

        if(x == n) return;

        nums[x] = nums[i] + nums[j];
        
        fibonacci(n,x+1, i+1, j+1, nums, result);
    }
}