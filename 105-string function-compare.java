class HelloWorld {
    public static void main(String[] args) {
        String s1 = ("vineet");
        String s2 = ("vineet");
        String s3 = new String("vineet");
        // s1 is not equal to s3 because of new String
        if (s1 == s3) {
            System.out.println("both strings are equal ");
        } else {
            System.out.println("both strings are not equal");
        }
        // s1.equals(s3) this functio used for see value are equal or not
        if (s1.equals(s3)) {
            System.out.println("both strings are equal ");
        } else {
            System.out.println("both strings are not equal");
        }
    }
}