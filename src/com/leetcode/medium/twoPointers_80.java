package com.leetcode.medium;

public class twoPointers_80 {
    public int removeDuplicates(int[] nums) {
        int slow=2;
        if (nums.length<=2)
        {
            return 0;
        }
        for (int fast=2;fast< nums.length;fast++)
        {
            if (nums[slow-2] != nums[fast])
            {
                nums[slow]=nums[fast];
                slow++;
        }

        }
        return slow;

    }
}
