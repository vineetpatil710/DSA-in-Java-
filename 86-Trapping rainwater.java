//trapping rain water in graph program
class HelloWorld {
    public static int trw(int hight[]) {
        int lhs[] = new int[hight.length];
        lhs[0] = hight[0];
        for (int a = 1; a < hight.length; a++) {
            lhs[a] = Math.max(lhs[a - 1], hight[a]);
        }
        /////////////////////
        int rhs[] = new int[hight.length];
        rhs[hight.length - 1] = hight[hight.length - 1];
        for (int b = hight.length - 2; b >= 0; b--) {
            rhs[b] = Math.max(rhs[b + 1], hight[b]);
        }
        ////////////////////////
        int rw = 0;
        for (int c = 0; c < hight.length; c++) {
            int wl = Math.min(rhs[c], lhs[c]);
            rw += wl - hight[c];
        }
        return rw;
    }
    public static void main(String[] args) {
        int hight[] = { 8, 1, 8, 5, 6, 10 };
        System.out.println("storage of trapped water is " + trw(hight));
    }
}
