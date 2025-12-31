public class PrimeCheck {
    public static void main(String[] args) {

        int n=22;
        boolean prime=true;
        for (int i=2;i<n;i++){
            if(n%i==0){
                prime=false;
                break;
            }
        }
        if(n<=1){
            prime=false;
            System.out.println("Not prime");
        }
        else{
            System.out.println("Prime");
        }

    }
}
