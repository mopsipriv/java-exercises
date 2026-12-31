package viikko2.task02;

public class MathUtil {
    public static int sum(int a, int b){
        return a + b;
    }

    public static int sum(int a, int b, int c){
        return a + b + c;
    }

    public static int sum(int[] nums){
        int result = 0;
        for(int i=0; i < nums.length; i++){
            result = nums[i] + result;
        }
        return result;
    }

    public static double sum(double[] nums){
        double result = 0;
        for(int a=0; a < nums.length; a++ ){
            result = nums[a] + result;
        }
        return result;
    }

    public static int max(int[] nums){
        int highest = nums[0];
        for(int i=1; i < nums.length; i++){
            if(nums[i] > highest){
                highest = nums[i];
            }
        }
        return highest;
    }

    public static int min(int[] nums){
        int lowest = nums[0];
        for(int a=1; a < nums.length; a++){
            if(nums[a] < lowest){
                lowest = nums[a];
            }
        }
        return lowest;
    }

    public static void main(String[] args) throws Exception{
        int[] nums = {5,4,3};
        double[] compare = {4.3, 6.3, 1.5};
        System.out.println(sum(2,3));
        System.out.println(sum(5,6,9));
        System.out.println(sum(nums));
        System.out.println(sum(compare));
        System.out.println(max(nums));
        System.out.println(min(nums));
    }
}
