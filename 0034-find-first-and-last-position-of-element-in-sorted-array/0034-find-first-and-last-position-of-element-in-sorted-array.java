class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] ans = new int[2];

        ans[0] = BS(nums, target, true);
        ans[1] = BS(nums, target, false);

        return ans;
    }

    public int BS(int[] nums, int target, boolean findFirst) {
        int s=0;
        int e= nums.length-1;
       int  ans=-1;

        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (nums[mid] < target) {
                s = mid + 1;
            } else if (nums[mid] > target) {
                e = mid - 1;
            } else if (nums[mid] == target) {
                ans= mid;
                if (findFirst) {
                    e = mid-1;
                } else {
                    s = mid+1;
                }
            }    
    }
    return ans;
    }
    }
