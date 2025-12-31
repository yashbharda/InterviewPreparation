public class divisibleBy3or5GivenRange {
    public static void main(String[] args) {
        int start=1;
        int end=20;

        for (int i=start;i<=end;i++){
            if(i%3==0){
                System.out.println("Division By 3: "+ i);
            }
            else if(i%5==0){
                System.out.println("Division by 5: "+ i);
            }
            else if(i%3==0 && i%5==0){
                System.out.println("Division by 3 or 5: "+i);
            }
        }
    }
}
