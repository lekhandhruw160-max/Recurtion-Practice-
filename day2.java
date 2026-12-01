public class day2 {

    public static void main(String args[]){

        int target = 15;
        int sum = 0;

        String subsets = "";

        subsets += 1;

        System.out.println(subsets);


    //     int[] nums = {1,8,3,55,2,5,7,4,3, 4,5,5};
    //     for(int i = 0; i < 3; i++) {
    //         sum += nums[i];
    //         subsets += nums[i];
    //     }

    //     slindingWindow(nums, 0, 3, sum, target);
    }


    // static void slindingWindow(int[] nums, int left, int right, int sum, int target, String subsets) {

    //     if(right >= nums.length){
    //         System.out.println("there is a  no such a three sub-sets ");
    //         return;
    //     }
    //     if( sum == target) {

    //         System.out.println("target is funded at index "+" "+left+" "+ right);
    //         return;
    //     }

    //     sum -= nums[left++];
    //     sum += nums[right++];

    //     slindingWindow(nums, left, right, sum, target);
    // }



}