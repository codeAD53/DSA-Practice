package Lessons;

import java.util.Scanner;

public class Demo {

    public static int[][] resultMatrix(int[][] A, int[][] B) {
        if (A.length != B.length) {
            throw new IllegalArgumentException("Matrices must have the same dimensions.");
        }

        int[][] result = new int[A.length][];
        for (int i = 0; i < A.length; i++) {
            if (A[i].length != B[i].length) {
                throw new IllegalArgumentException("Matrices must have the same dimensions.");
            }
            result[i] = new int[A[i].length];
            for (int j = 0; j < A[i].length; j++) {
                result[i][j] = A[i][j] + B[i][j];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int R = sc.nextInt();
        int C = sc.nextInt();

        int[][] A = new int[R][C];
        int[][] B = new int[R][C];

        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                A[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                B[i][j] = sc.nextInt();
            }
        }

        int[][] result = resultMatrix(A, B);
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                if (j > 0) {
                    System.out.print(" ");
                }
                System.out.print(result[i][j]);
            }
            System.out.println();
        }
        sc.close();
    }
}
