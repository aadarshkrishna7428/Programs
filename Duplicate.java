import java.util.Scanner;
public class Duplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        char [] b = a.toCharArray();
        for(int i = 0; i < b.length; i++)
        {
            boolean c = false;
            for(int j = 0; j < i; j++)
            {
                if(b[i] == b[j])
                {
                    c = true;
                    break;
                }
            }
            if(c == false)
            {
                System.out.print(b[i]);
            }
        }
    }
}
