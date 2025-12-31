import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CountWord {
    public static void main(String[] args) {

        String value="java is easy and java is powerful";

        String[] word=value.toLowerCase().split(" ");

        Map<String, Integer> map=new HashMap<>();

        for (String words:word){
            if(map.containsKey(words)){
                map.put(words,map.get(words)+1);
            }
            else{
                map.put(words,1);
            }
        }
        System.out.println(map);


    }

}
