from functools import cache
class Solution:
    @cache
    def up(self, i, j, m, n, og):
        if i >= m or j >= n:
            return 0

        if og[i][j] == 1:
            return 0

        if i == m-1 and j == n-1:
            return 1

        down = self.up(i+1, j, m, n, og)
        right = self.up(i, j+1, m, n, og)

        return down + right
    def uniquePathsWithObstacles(self, og: List[List[int]]) -> int:
        m = len(og)
        n = len(og[0])
        og = tuple(tuple(row) for row in og)
        return self.up(0, 0, m, n, og)

        