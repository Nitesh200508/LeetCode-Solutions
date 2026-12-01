class Solution:
    def nthUglyNumber(self, n: int, a: int, b: int, c: int) -> int:

        def lcm(x, y):
            return (x * y) // math.gcd(x, y)

        import math

        ab = lcm(a, b)
        bc = lcm(b, c)
        ac = lcm(a, c)
        abc = lcm(ab, c)

        l, r = 1, 2000000000

        while l < r:
            mid = l + (r - l) // 2

            count = (mid // a + mid // b + mid // c
                     - mid // ab - mid // bc - mid // ac
                     + mid // abc)

            if count >= n:
                r = mid
            else:
                l = mid + 1

        return l
