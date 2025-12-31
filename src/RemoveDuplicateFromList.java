import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RemoveDuplicateFromList {
    public static void main(String[] args) {

        List<Integer> list= new ArrayList(Arrays.asList(1,2,3,2,4,5,1));
        List<Integer> list1 = list.stream().distinct().toList();
        System.out.println(list1);
    }
}
