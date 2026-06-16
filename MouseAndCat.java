class MouseAndCat {
    public static void main(String[] args) {
        int cat_a = 20;
        int cat_b = 30;
        int mouse_c = 10;   
        int res_a = Math.abs(cat_a - mouse_c);
        int res_b = Math.abs(cat_b - mouse_c);
        if (res_a < res_b)
            System.out.println("Cat A will Catch the mouse!!");
        else if (res_b < res_a)
            System.out.println("Cat B will catch the mouse!!");
        else
            System.out.println("Mouse will escape");
    }
}