package dsa.Patterns;

public class RepeatedAlphabetTriangle {
    public static void main(String[] args) {
        char n = 'E';
        for (char c = 'A'; c <= n; c++) {
            for (char ch = 'A'; ch <= c; ch++) {
                System.out.print(c);
            }
            System.out.println();
        }
    }

}
    

