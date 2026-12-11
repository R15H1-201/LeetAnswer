class Solution:
    def canMakeSubsequence(self, s: str, t: str) -> bool:
        n, m = len(s), len(t)

        # left_end[i]: earliest index in t matching s[i] when scanning left-to-right
        left_end = [m] * n
        j = 0
        for i in range(n):
            while j < m and t[j] != s[i]:
                j += 1
            if j == m:
                break
            left_end[i] = j
            j += 1

        # Already a subsequence without any replacement
        if left_end[n - 1] < m:
            return True

        # right_start[i]: latest index in t matching s[i] when scanning right-to-left
        right_start = [-1] * n
        j = m - 1
        for i in range(n - 1, -1, -1):
            while j >= 0 and t[j] != s[i]:
                j -= 1
            if j < 0:
                break
            right_start[i] = j
            j -= 1

        # Try replacing s[k]
        for k in range(n):
            min_pos = 0 if k == 0 else left_end[k - 1] + 1
            max_pos = (m - 1) if k == n - 1 else right_start[k + 1] - 1
            if min_pos <= max_pos:
                return True

        return False
