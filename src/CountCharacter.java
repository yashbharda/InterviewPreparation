import java.util.HashMap;
import java.util.Map;

public class CountCharacter {
    public static void main(String[] args) {
        String value="SATISH";
        String name=value.toLowerCase();

        Map<Character, Integer> map=new HashMap<>();

        for (char ch:name.toCharArray()){
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }
            else {
                map.put(ch,1);
            }
        }
        System.out.println(map);

    }
}
