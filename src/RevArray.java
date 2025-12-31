import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RevArray {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>(Arrays.asList(10,20,30,40));
        ArrayList<Integer> revList=new ArrayList<>();
        for (int i=list.size()-1;i>=0;i--){
            revList.add(list.get(i));
        }
        System.out.println(revList);
    }
}
