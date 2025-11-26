import java.util.*;
class prime{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // int n = 36;
        boolean isPrime = true;
        for(int i=2;i<=n/2;i++){
            if(n%i==0){
                isPrime= false;
                break;
            }
        }
        if(isPrime) 
            { 
            System.out.println("prime");
        }
        else{
            System.out.println("not prime");
        }
        sc.close();
    }
}

