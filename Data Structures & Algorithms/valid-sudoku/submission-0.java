class Solution {
    public boolean isValidSudoku(char[][] board) {
         
        // checking every row
        for (int rowNum = 0; rowNum < 9; rowNum++) {
            if (isRowValid(board, rowNum) != true) return false;
        }

        // checking every column
        for (int colNum = 0; colNum < 9; colNum++) {
            if (isColValid(board, colNum)!= true) return false;
        }

        // checking every box
        for (int colNum = 0; colNum <= 6; colNum +=3) {
            for (int rowNum = 0; rowNum<=6; rowNum +=3) {

                if (isBoxValid(board, rowNum, colNum) != true) return false;
            }
        }
        return true; 
    }

    public static boolean isRowValid(char[][] board, int r) {
        Set<Character> seen = new HashSet<>();

        for (int c = 0; c < 9; c++) {
            char val = board[r][c];
            if (val == '.') {
                continue;
            }
            if (seen.contains(val)) {
                return false;
            } else
                seen.add(val);

        }
        return true;
    }

    public static boolean isColValid(char[][] board, int c) {
        Set<Character> seen = new HashSet<>();

        for (int r = 0; r < 9; r++) {
            char val = board[r][c];

            if (val == '.') {
                continue;
            }
            if (seen.contains(val)) {
                return false;
            } else
                seen.add(val);
        }
        return true;
    }

    public static boolean isBoxValid(char[][] board, int startRow, int startCol) {
        Set<Character> seen = new HashSet<>();

        for (int r = startRow; r < startRow + 3; r++) {
            for (int c = startCol; c < startCol + 3; c++) {
                char val = board[r][c];

                if (val == '.') {
                    continue;
                }
                if (seen.contains(val)) {
                    return false;
                } else
                    seen.add(val);
            }
        }
        return true;
    }
}
