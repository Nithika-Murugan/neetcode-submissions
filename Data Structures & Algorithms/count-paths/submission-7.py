from functools import cache
class Solution:
    @cache
    def up(self,i,j,m,n):
        if (i >= m or j >= n):
            return 0
        if (i == m-1 and j == n-1):
            return 1
        down=self.up(i+1,j,m,n);
        right=self.up(i,j+1,m,n);
        return down+right
    def uniquePaths(self, m: int, n: int) -> int:
        return self.up(0,0,m,n)

