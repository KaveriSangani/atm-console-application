package com.javaproject;

import java.util.Scanner;

public class TicTacToe {
	
	static char currentPlayer='X';
	static char[][]arr= {
			{' ',' ',' '},
			{' ',' ',' '},
			{' ',' ',' '}	
	};
	static void board() {
		for(int i=0;i<3;i++) {
			System.out.println("----------------");
			for(int j=0;j<3;j++) {
				System.out.print("| "+arr[i][j]+" ");
			}
			System.out.println("|");
		}
		System.out.print("-----------------");
	}
	static boolean  isValid(int row, int col) {
		if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }
        if (arr[row][col] != ' ') {
            return false;
        }
        return true;
	}
	static boolean isWinner() {
		for (int i = 0; i < 3; i++) {
			for(int j=0;j<3;j++) {
//				if ((arr[i][0] == currentPlayer && arr[i][1] == currentPlayer && arr[i][2] == currentPlayer) || 
//		                (arr[0][i] == currentPlayer && arr[1][i] == currentPlayer && arr[2][i] == currentPlayer)) {
//		                return true;
//		            }
				
				 // Row check
		        if (arr[i][0] == currentPlayer && arr[i][1] == currentPlayer && arr[i][2] == currentPlayer) {
		            return true;
		        }

		        // Column check
		        if (arr[0][i] == currentPlayer && arr[1][i] == currentPlayer && arr[2][i] == currentPlayer) {
		            return true;
		        }
			}
            
        }
        if ((arr[0][0] == currentPlayer && arr[1][1] == currentPlayer && arr[2][2] == currentPlayer) ||
            (arr[0][2] == currentPlayer && arr[1][1] == currentPlayer && arr[2][0] == currentPlayer)) {
            return true;
        }
        return false;
    } 
	static boolean isDraw() {
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				if(arr[i][j]==' ') {
					return false;
				}
			}
		}
		return true;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		boolean game=false;
		
		
		while(!game) {
			board();
			System.out.println(currentPlayer+"--> choice");
			System.out.println("enter a row :");
			int row=sc.nextInt();
			System.out.println("enter a column :");
			int col=sc.nextInt();
			if(isValid(row,col)) {
				arr[row][col]=currentPlayer;
				if(isWinner()) {
					board();
					System.out.println(currentPlayer+" is winner");
					game=true;
				}
				if(isDraw()) {
					board();
					System.out.println("draw");
					game=true;
				}
//				if(play=='X') {
//					play='O';	
//				}
//				else {
//					play='X';
//				}		
				currentPlayer=currentPlayer=='X'?'O':'X';
				
			}else {
				System.out.println("Invalid Position");
				continue;
			}
			
			
			
		}
		
	}

}
