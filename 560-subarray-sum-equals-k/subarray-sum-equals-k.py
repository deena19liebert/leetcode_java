class Solution:
    def subarraySum(self, nums: List[int], k: int) -> int:
        sum = 0
        count = 0

        freq = {0: 1}

        for num in nums:
            sum += num
            if sum - k in freq:
                count += freq[sum - k]
            freq[sum] = freq.get(sum, 0) + 1

        return count