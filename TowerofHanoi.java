class TowerofHanoi {
    public static void TowerHanoi(int n, char s, char d, char aux) {
        if (n == 0) {
            return;
        } else {
            TowerHanoi(n - 1, s, aux, d);
            System.out.println("Disk" + n + "transfer from " + s);
            TowerHanoi(n - 1, aux, s, d);
        }
    }
    public static void main(String[] args) {
        TowerHanoi(3,'A','C','B');
    }
}
