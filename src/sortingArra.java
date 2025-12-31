public class sortingArra {
    public static void main(String[] args) {
        int[] arr={13,10,14,5,3};

        for (int i=0;i<=arr.length;i++){
            for (int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[i]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        for (int n:arr){
            System.out.println(n);
        }
    }
}
