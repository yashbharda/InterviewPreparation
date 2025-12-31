import java.util.HashMap;
import java.util.Map;

public class HashmapStudent {
    public static void main(String[] args) {
        Map<String, String> map=new HashMap<>();
        map.put("LALO","A+");
        map.put("SATYO","D");
        map.put("MODI","E");
        map.put("DHERI","B");

        map.forEach((k,v)-> System.out.println(k + ": "+v));

//        for (Map.Entry<String, String> s:map.entrySet()){
//            System.out.println(s);
//        }
    }
}
