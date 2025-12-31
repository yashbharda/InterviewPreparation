import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class RemoveEvenFromArraylist {
    public static void main(String[] args) {
        List<Integer> list =new ArrayList<>(Arrays.asList(10,3,7,8,2,5,1,4,9,6));
        Iterator<Integer> itr=list.iterator();
        while (itr.hasNext()){
            int n=itr.next();
            if(n%2==0){
                itr.remove();
            }
        }
        System.out.println(list);

    }
}
