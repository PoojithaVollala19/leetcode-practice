// 255 ms | 25.9 MB
class Solution(object):
    def maximalSquare(self, matrix):
        ex = []  # DP table to store side length of largest square ending at (i, j)

        # If the matrix is empty, return 0 (no square possible)
        if not matrix:
            return 0
        else:
            m = len(matrix)      # Number of rows
            n = len(matrix[0])   # Number of columns

            # Initialize DP matrix with zeros (same size as input matrix)
            for i in range(m):
                row = []
                for j in range(n):
                    row.append(0)
                ex.append(row)

            side = 0  # To keep track of the maximum square side length found so far

            # Traverse through each cell of the matrix
            for i in range(0, m):
                for j in range(0, n):

                    # For the first row or first column
                    if i == 0 or j == 0:
                        if matrix[i][j] == "1" or matrix[i][j] == 1:
                            ex[i][j] = 1

                    # For other cells
                    else:
                        if matrix[i][j] == "1" or matrix[i][j] == 1:
                            ex[i][j] = min(ex[i-1][j], ex[i][j-1], ex[i-1][j-1]) + 1

                    # Update the maximum square side length found so far
                    side = max(side, ex[i][j])

            # Return the area of the largest square (side²)
            return side ** 2


# Main function to test the solution
def main():
    # Example input matrix (binary matrix as list of strings)
    matrix = [
        ["1", "0", "1", "0", "0"],
        ["1", "0", "1", "1", "1"],
        ["1", "1", "1", "1", "1"],
        ["1", "0", "0", "1", "0"]
    ]

    # Create Solution object
    sol = Solution()

    # Call maximalSquare and print result
    result = sol.maximalSquare(matrix)
    print(result)


# Run main function
if __name__ == "__main__":
    main()