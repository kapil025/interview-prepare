package com.learning.Neetcode150.Array;

import java.util.HashSet;
import java.util.Set;

public class ValidSudoku {

    public static void main(String[] args) {

        char[][] c =
                {{'1','2','.','.','3','.','.','.','.'},{'4','.','.','5','.','.','.','.','.'},{'.','9','1','.','.','.','.','.','3'},
                        {'5','.','.','.','6','.','.','.','4'},{'.','.','.','8','.','3','.','.','5'},{'7','.','.','.','2','.','.','.','6'},
                        {'.','.','.','.','.','.','2','.','.'},{'.','.','.','4','1','9','.','.','8'},{'.','.','.','.','8','.','.','7','9'}};
        char[][] b1= {{'1','2','.','.','3','.','.','.','.'},
            {'4','.','.','5','.','.','.','.','.'},
            {'.','9','8','.','.','.','.','.','3'},
            {'5','.','.','.','6','.','.','.','4'},
            {'.','.','.','8','.','3','.','.','5'},
            {'7','.','.','.','2','.','.','.','6'},
            {'.','.','.','.','.','.','2','.','.'},
            {'.','.','.','4','1','9','.','.','8'},
            {'.','.','.','.','8','.','.','7','9'}};
        System.out.print(isValidSudoku(c));
    }

    public static boolean isValidSudoku(char[][] board) {

        Boolean isValid = true;

        for (int i=0;i<board.length;i++){
            Set<Integer> rowSet = new HashSet<>();
            Set<Integer> columnSet = new HashSet<>();
            for (int j=0;j<board.length;j++){
                if(board[i][j] != '.'){
                    int num = board[i][j] - '0';
                    if(!(num >0 && num <10)){
                        return false;
                    }
                    boolean isAdded = rowSet.add(num);
                    if(!isAdded){
                        return false;
                    }
                }

                if(board[j][i] != '.'){
                    int num = board[j][i] - '0';
                    if(!(num >0 && num <10)){
                        return false;
                    }
                    boolean isAdded = columnSet.add(num);
                    if(!isAdded){
                        return false;
                    }
                }

            }
            System.out.print("\n");
        }




        return isValid;
    }
}
