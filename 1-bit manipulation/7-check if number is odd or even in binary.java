class HelloWorld {
    public static void OddOrEven(int num){
        int n=1;
        if ((num & n)==1) {
            System.out.println("Binarry "+num+" is odd ");
        }else{
            System.out.println("Binarry "+num+" is even");
        }
    }
    public static void main(String[] args) {
        OddOrEven(111);
    }
}
