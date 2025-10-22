//boilerplate code must be written before the running  your code
class HelloWorld {
    public static int fac(int n) {
        // f=1
        int f = 1;
        // for loop used to caculate factorial
        for (int i = 1; i <= n; i++) {
            f = f * i;
        }
        // return factorial
        return f;
    }

    public static void main(String[] args) {
        int n = 6;
        // send n to fac to caculate factorial and send value to sum
        int sum = fac(n);
        // print sum given by fac
        System.out.println(sum);
    }
}