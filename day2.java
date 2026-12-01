import java.util.ArrayList;
import java.util.List;

public class day2 {

    public static void main(String args[]){

        int target = 15;
        int sum = 0;

        ArrayList<Integer> arr = new ArrayList<>();
       


        int[] nums = {1,8,3,55,2,5,7,4,3, 4,5,6};
        for(int i = 0; i < 3; i++) {
            sum += nums[i];

            arr.add(nums[i]);

            
        }
        System.out.println(arr);

        slindingWindow(nums, 0, 3, sum, target, arr);
    }


    static void slindingWindow(int[] nums, int left, int right, int sum, int target,List<Integer> arr) {

        System.out.println(arr);

        if( sum == target) {

            System.out.println("Congratulation ! target is funded at index "+" "+left+" "+ right);
            return;
        }

        if(right >= nums.length){
            System.out.println("there is a  no such a three sub-sets ");
            System.out.println(right + " " + "Anfortunatlly the length of array. so we can not run this recution we must have to stop this recurtion");
            return;
        }
      

      
        arr.removeFirst();

        sum -= nums[left++];

        arr.add(nums[right]);
        sum += nums[right++];

        slindingWindow(nums, left, right, sum, target, arr);
    }



}