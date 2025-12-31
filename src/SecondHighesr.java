import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SecondHighesr {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>(Arrays.asList(10,30,50,40));

        Collections.sort(list);
        int secondHighest=list.get(list.size()-2);
        System.out.println(secondHighest);
    }
}
