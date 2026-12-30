
class Solution:
    def solveNQueens(self, n: int) -> List[List[str]]:

        ans = []
        board = [["."] * n for _ in range(n)]

        def helper(row):

            if row == n:
                ans.append(["".join(r) for r in board])
                return

            for col in range(n):

                if col in cols or (row - col) in diag1 or (row + col) in diag2:
                    continue

                board[row][col] = "Q"
                cols.add(col)
                diag1.add(row - col)
                diag2.add(row + col)

                helper(row + 1)

                board[row][col] = "."
                cols.remove(col)
                diag1.remove(row - col)
                diag2.remove(row + col)

        cols = set()
        diag1 = set()
        diag2 = set()

        helper(0)

        return ans
