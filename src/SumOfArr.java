public class SumOfArr {
    public static void main(String[] args) {
        int[] num = {10, 20, 30, 40};
        int sum = 0;
//        for (int i = 0; i < num.length; i++) {
//            sum = sum + num[i];
//        }
        for (int x:num){
//            sum=sum+x;
        }
        System.out.println(sum);


        int num1=123987;
        int sum1=0;
        while(num1>0){
            int digit=num1%10;
            sum1=sum1+digit;
            num1=num1/10;
        }
        System.out.println(sum1);
    }

}
