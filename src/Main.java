import java.util.*;
public class Main {
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> zem = new HashMap<>();
        int[] ans = new int[2];
        for (int i = 0; i < nums.length; i++)
        {
            zem.put(nums[i], i);
        }
        for (int i = 0; i < nums.length; i++)
        {
            if (zem.containsKey(target - nums[i]) && i != zem.get(target - nums[i])){
                ans[0] = i;
                ans[1] = zem.get(target - nums[i]);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums = {2,7,11,15};
        int target = 9;
        int[] ans = twoSum(nums, target);
        System.out.println(ans[0] + " " + ans[1]);
    }
}