import java.util.Scanner;

class GFG {
    static int SumOfNums(int n){
        if(n == 0) return 0;
        return n + SumOfNums(n - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // code here
        System.out.println(SumOfNums(n));
        
    }
}