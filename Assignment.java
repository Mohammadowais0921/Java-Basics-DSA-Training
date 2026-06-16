class Assignment {
    public static void main(String[] args) {
        int[] alice = { 1, 2, 7 };
        int[] bob = { 9, 2, 3 };
        int acount = 0;
        int bcount = 0;
        for (int i = 0; i < alice.length; i++) {
            if (alice[i] > bob[i])
                acount++;

            else if (bob[i] > alice[i])
                bcount++;

        }
        System.out.println("ALice points are:" + acount);
        System.out.println("BOB points are:" + bcount);

    }
}
