class SamHouseCounting {
    public static void main(String[] args) {
        int a = 5, b = 23, s = 7, t = 17;
        int[] apples = { 5, 6, -2, 12 };
        int[] oranges = { -9, -7, 8, 2 };
        int applesCount = 0, orangesCount = 0;
        for (int i = 0; i < apples.length; i++) {
            if (a + apples[i] >= s && a + apples[i] <= t)
                applesCount++;
        }

        for (int i = 0; i <oranges.length; i++) {
            if (b + oranges[i] >= s && b + oranges[i] <= t)
                orangesCount++;

        }

        System.out.println("Apples count is :" + applesCount);
        System.out.println("Oranges count is :" + orangesCount);
    }
}
