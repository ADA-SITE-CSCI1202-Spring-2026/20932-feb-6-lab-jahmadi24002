import java.util.Scanner;

public class Sum_of_Odds{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        int sum = 0;
        
        for (int i = a; i <= b; i++){
            if (i % 2 != 0){
                sum+=i;
            }
        }

        System.err.println(sum);
    }
}