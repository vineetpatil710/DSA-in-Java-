class HelloWorld {
    public static void subarrays(int num[]) {
        int currsum = 0;
        int large = Integer.MIN_VALUE;
        int prefix[] = new int[num.length];
        prefix[0] = num[0];
        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + num[i];
        }
        for (int a = 0; a < num.length; a++) {
            int start = a;
            for (int b = a; b < num.length; b++) {
                int end = b;
                currsum = start == 0 ? prefix[end] : prefix[end] - prefix[start - 1];
                if (large < currsum) {
                    large = currsum;
                }
            }

        }
        System.out.println("largest number is " + large);
    }

    public static void ka(int num[]) {
        int ms = Integer.MIN_VALUE;
        int cs = 0;
        for (int i = 0; i < num.length; i++) {
            cs = cs + num[i];
            if (cs < 0) {
                ms=ms==Math.max(cs, ms)?ms:ms=Math.max(cs, ms); 
            }

        }
        System.out.println("our max subarray sum is :: " + ms);
    }

    public static void main(String[] args) {
        int num[] = { -2, -3, -4, -2, -2, -1, -5, -3 };
        ka(num);
        System.out.println("//////////////////");
        subarrays(num);
    }
}
