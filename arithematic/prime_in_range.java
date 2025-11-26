import java.util.*;
class prime_in_range{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int lower = sc.nextInt();
        int upper = sc.nextInt();
        for(int num=lower; num<=upper; num++){
            boolean isPrime = true;
            if(num <= 1) {
                isPrime = false;
            } else {
                for(int i=2; i<=num/2; i++){
                    if(num % i == 0){
                        isPrime = false;
                        break;
                    }
                }
            }
            if(isPrime){
                System.out.print(num+" ");
            }
        }
        sc.close();
    }
}