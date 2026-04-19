package com.leetcode.easy;

public class twoPointers_27 {
    public int removeElement(int[] nums, int val) {
        int slow=0;
        int k=0;
        for (int fast=0;fast<nums.length;fast++)
        {
            if (nums[fast]!=val)
            {
                nums[slow]=nums[fast];
                slow++;
            }
        }
        return slow;

    }
}
