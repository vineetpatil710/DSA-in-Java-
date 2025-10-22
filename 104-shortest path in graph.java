class HelloWorld {
    public static float getshortestpath(String path) {
        int x = 0;
        int y = 0;
        for (int i = 0; i < path.length(); i++) {
            char c = path.charAt(i);
            if (c == 'S') {
                y--;
            } else if (c == 'N') {
                y++;
            } else if (c == 'W') {
                x--;
            } else {
                x++;
            }
        }
        int x2 = x * x;
        int y2 = y * y;
        return (float) Math.sqrt(y2 + x2);
    }

    public static void main(String[] args) {
        String path = "WNEENESENNN";
        System.out.println(getshortestpath(path));
    }
}