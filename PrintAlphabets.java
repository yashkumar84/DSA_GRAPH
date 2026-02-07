public class PrintAlphabets {
    static void printWords(int n, String result) {
        if (result.length() == n) {
            System.out.println(result);
            return;
        }
        for (char i = 'A'; i <= 'Z'; i++) {
            printWords(n, result + i);
        }
    }

    public static void main(String[] args) {
        int n = 2;
        printWords(n, "");
    }
}