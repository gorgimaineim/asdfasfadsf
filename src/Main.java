void main(String[] args) {

    System.out.println(method3(3,3));
}
public static int method2(int x) {
    if (x == 0) {
        return 1; // 10^0 = 1
    }
    return 10 * method2(x - 1);
}
public static int method3(int x, int y) {
    if (y == 0) {
        return 1;
    }
    return x * method3(x, y - 1);
}


