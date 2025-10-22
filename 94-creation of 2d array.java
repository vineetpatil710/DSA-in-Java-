import java.util.Scanner;

class HelloWorld {
    public static boolean search(int matrix[][], int num) {
        System.out.println();
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[0].length; column++) {
                if (matrix[row][column] == num) {
                    System.out.println(
                            "matrix " + num + " is present in row " + (column + 1) + " and column " + (row + 1));
                    return true;
                }
            }
        }
        System.out.println("matrix " + num + " is not present");
        return false;
    }

    public static void main(String[] args) {

        // creating 2d array
        int matrix[][] = new int[2][5];

        // input function for matrix
        Scanner sc = new Scanner(System.in);

        // n is row=row matrix size and n is column=column matrix size
        int row = matrix.length, column = matrix[0].length;

        // printing row and column using nested loop
        for (int r = 0; r < row; r++) {
            for (int c = 0; c < column; c++) {
                System.out.println("Enter matrix ");
                matrix[r][c] = sc.nextInt();
            }
        }
        System.out.println();
        System.out.println("Your matrix is : ");
        // printing the matrix
        for (int r = 0; r < row; r++) {
            for (int c = 0; c < column; c++) {
                System.out.print(matrix[r][c] + " ");
            }
            System.out.println();
        }

        System.out.println(search(matrix, 5));

    }
}