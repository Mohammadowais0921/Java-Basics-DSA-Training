//  class ReverseEachDigitinArraymethod {
//     public static int reverse(int nums[]){
//            int rev=0;
//            for(int i=0;i<nums.length;i++){
//             int rem=nums[i]%10;
//             rev=rev*10+rem;
//             nums[i]=nums[i]/10; 
//            }
// return rev;
//         }
//     public static void main(String[] args) {
//         int[] nums={134,674,454,901};
//         System.out.println("Reversed number: " + reverse(nums));

//     }
// }
class ReverseEachDigitinArraymethod {

    public static void reverse(int nums[]) {

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int rev = 0;
            while (num != 0) {
                int rem = num % 10;
                rev = rev * 10 + rem;
                num = num / 10;
            }

            System.out.println(rev);
        }
    }

    public static void main(String[] args) {

        int[] nums = { 134, 674, 454, 901 };

        reverse(nums);

    }
}