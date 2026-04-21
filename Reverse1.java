import java.util.Scanner;

public class Reverse1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String A = sc.nextLine();

        String[] B = A.split(" ");

        for (int i = 0; i < B.length; i++) {

            String current = B[i];
            char ch[] = current.toCharArray();

            String C = "";

            for (int k = ch.length - 1; k >= 0; k--) {
                C += ch[k];
            }

            System.out.print(C + " ");
        }
    }
}