class CountNoOfVowelsinString {
    public static void main(String[] args) {
        String name = "Owais";
        int len = name.length();
        int count = 0;
        for (int i = 0; i < len; i++) {
            if (name.charAt(i) == 'a' || name.charAt(i) == 'i' || name.charAt(i) == 'o' || name.charAt(i) == 'u') {
                count = count + 1;
            }
        }
        System.out.println("The number of vowels in String " + name + " is " + count);
    }
}
