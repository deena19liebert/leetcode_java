class Solution:
    def twoSum(self, nums: list[int], target: int) -> list[int]:
        left = 0
        right = len(nums)-1
        sum = 0

        while left < right:
            sum = nums[left]+nums[right]
            if sum > target:
                sum -= nums[right]
                right -= 1
            elif sum < target:
                sum -= nums[left]
                left += 1
            else:
                return [left+1, right+1]

        return []

        