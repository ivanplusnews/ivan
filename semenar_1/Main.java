import java.util.*;

public class Main
{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);
        int a, b;
        
        // Используем nextInt() для чтения целых чисел
        a = scan.nextInt();
        b = scan.nextInt();
        
        System.out.println("C = " + (a + b));
        
        scan.close(); // рекомендуется закрывать Scanner
    }
}