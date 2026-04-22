class Sequence {
    public static void main(String[] args) {
        System.out.println();
        int first = 0;
        int second = 3;

        for (int i = 1; i <= 9; i++) {
            int third = first + second;
            System.out.println(first + " " + second + " " + third);

            first = third;
            second++;
        }
        System.out.println();
    }
}
