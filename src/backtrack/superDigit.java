package backtrack;

public class superDigit {
    public static void main(String[] args) {
        superDigit("148", 4);
    }

    public static int superDigit(String n, int k) {
        if (n.length() == 1) {
            return Integer.parseInt(n);
        }

        int sum = 0;
        for (int i = 0; i < n.length(); i++) {
            sum += Integer.parseInt(String.valueOf(n.charAt(i)));
        }
        String n1 = String.valueOf(sum);
        return superDigit(n1, n1.length());
    }
}
