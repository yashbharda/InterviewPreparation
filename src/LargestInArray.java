public class LargestInArray {
    public static void main(String[] args) {
        int[] arr={10,20,60,30,40};
        int max=arr[0];
        int min=arr[0];

        for (int i=1;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
            else if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println(min);
        System.out.println(max);
    }
}