package Arrays;
import java.util.*;

public class leaderinarray {
    public static List<Integer> leaders(int[] nums) {
        List<Integer> list = new ArrayList<>();
        int n=nums.length;
        list.add(nums[n-1]);
        int leader=nums[n-1];
        for(int i=n-2;i>=0;i--){
            if(nums[i]>leader){
                list.add(nums[i]);
                leader=nums[i];
            }
        }
        Collections.reverse(list);
        return list;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] nums = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        List<Integer> result = leaders(nums);

        System.out.println("Leaders: " + result);
    }
}

