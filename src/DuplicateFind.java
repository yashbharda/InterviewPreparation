import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DuplicateFind {
    public static void main(String[] args) {

        List<Integer> list=new ArrayList<>(Arrays.asList(1,2,2,3,4,1));

        for (int i=0;i<list.size();i++){
            for (int j=i+1;j<list.size();j++){
                if(list.get(i).equals(list.get(j))){
                    list.remove(j);
                    j--;

                }
            }
        }
        System.out.println(list);
    }
}
