# Dem so luong chia cho a/b/c tai mid de dung binsearch
# Khi ma count >= n thi duyet tim so be nhat co the, tai do so do cung chia het cho a-b-c.

import math

class Solution:
    def lcm(self, a: int, b: int) -> int:
        return a*b // math.gcd(a, b)

    def countN(self, n, a, b, c, d):
        return d / a + d /b + d / c - d / self.lcm(a, b) - d / self.lcm(b, c) - d / lcm(a, c) + d / (self.lcm(self.lcm(a,b), c))

    def binSearchUg(self, n, a, b, c, lo, high):
        mid = lo + (high - lo) // 2

        while (lo <= high):
            mid = lo + (high - lo) // 2

            cur = self.countN(n, a, b, c, mid)
            if (lo == high and cur == n):
                break
            if (cur >= n):
                high = mid
            else:
                lo = mid + 1
        return mid
    
    def nthUglyNumber(self, n: int, a: int, b: int, c: int) -> int:
        return self.binSearchUg(n, a, b, c, 1, 2 * 10**9)
        

    
