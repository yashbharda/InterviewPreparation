import java.util.*;

public class FindSecondHighest {
    public static void main(String[] args) {

        List<Integer> list=new ArrayList<>(Arrays.asList(10,20,30,40,50));
        List<Integer> list1 = list.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().stream().toList();
        System.out.println(list1);
    }
}
