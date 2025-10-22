//logical operators
class HelloWorld {
    public static void main(String[] args) {
        // logical operators using and (&&)
        // Example
        System.out.println("\nlogical operators using and (&&) ");
        System.out.println((10 < 15) && (50 > 20));
        System.out.println((10 != 12) && (13 == 13));
        System.out.println((12 != 12) && (12 == 12));
        System.out.println((12 == 12) && (12 == 10));
        // logical operators using or (||) opertion
        // Example
        System.out.println("\nlogical operators using or (||) ");
        System.out.println((12 == 12) || (12 == 12));
        System.out.println((10 != 100) || (100 == 100));
        System.out.println((12 > 120) || (12 < 123));
        System.out.println((150 != 120) || (150 == 150));
        // logical operators using not (!)
        // Example
        System.out.println("\nlogical operators using not (!) ");
        System.out.println(!(123 == 23));
        System.out.println(!(100 == 100));
        System.out.println(!(150 != 120) || (150 == 150));
        System.out.println(!(12 != 12) && (12 == 12));

    }
}