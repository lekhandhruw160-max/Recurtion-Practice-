public class  day1 {


    public static void main(String args[]){
        // System.out.println("lekhan dhruw ");

        int[] nums = {1,2,3,5,6,7,8,9,10};


        // System.out.println(Binnery(nums,0, nums.length-1, 5));
        // print(0);

    }


    pu

    public static void print(int n){

        if( n >= 5){

            return;

        }
       

        print(n + 1);

         System.out.println("n ki value " +" "+ n);
    }

    static int Binnery(int[] nums, int left, int right, int target){

        int mid = left + (right - left)/2;

        if( nums[mid] == target){

            System.out.println(left +" "+ right);

            return mid;
        }

        else if( nums[mid] > target){

            right = mid - 1;

        }

        else {

            left = mid + 1;
        }

        return Binnery(nums,left, right, target);

    }

}