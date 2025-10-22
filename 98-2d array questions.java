class HelloWorld {
    public static void sum_of_the_numbers_in_the_second_row(int matrix[][]) {
        int sum = 0;
        for (int i = 0; i < matrix[2].length; i++) {
            sum += matrix[2][i];
        }
        System.out.println(sum);
    }

    public static void sum6(int matrix[][], int key) {
        int sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (key == matrix[i][j]) {
                    sum = sum + matrix[i][j];
                }
            }
        }
        System.out.println("totle sum of " + key + " is " + sum);
    }

    public static void main(String[] args) {
        int matrix[][] = {
                { 1, 2, 3, 4, 5, 6, 7 },
                { 1, 2, 6, 2, 6, 1, 5 },
                { 6, 3, 4, 8, 6, 3, 1 },
                { 1, 3, 2, 1, 5, 6, 7 },
                { 5, 1, 2, 6, 7, 8, 9 }, };
        int key = 6;
        sum6(matrix, key);
        sum_of_the_numbers_in_the_second_row(matrix);

    }
}