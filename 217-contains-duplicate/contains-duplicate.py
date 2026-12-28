class Solution:
    def containsDuplicate(self, nums: list[int]) -> bool:
        unique = set()
        for num in nums:
            unique.add(num)
        unique_len = len(unique)
        dup_len = len(nums)
        if unique_len != dup_len:
            return True
        return False
        