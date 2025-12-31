public class SumOfEven {
    public static void main(String[] args) {
        int num=583624;
        int sum=0;
        int odd=0;
        while(num>0){
            int digit=num%10;
            if(digit%2==0){
                sum=sum+digit;
            }
            else{
                odd=odd+digit;
            }
            num=num/10;
        }
        System.out.println(odd);
        System.out.println(sum);

    }


}
