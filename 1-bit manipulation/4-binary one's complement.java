class HelloWorld {
    public static void main(String[] args) {
        System.out.println(~-5);
        //Binary one complement 
        //1 step is (0000000000101)=5
        //2 step is (1111111111010)
        //3 step is (0000000000101)=55
        //adding 1 to binary 5
        //4 step is (0000000000101)+1=(000000000110)=-6
    }
}
