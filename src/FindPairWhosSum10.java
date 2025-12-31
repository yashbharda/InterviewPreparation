import java.util.HashMap;
import java.util.Map;


public class FindPairWhosSum10 {
    public static void main(String[] args) {

        int[] arr={8,7,3,5,2,5};
        int target=10;


        Map<Integer, Integer> map=new HashMap<>();
        for (int num:arr)
        {
            int compliment=target-num;
            if(map.containsKey(compliment))
            {
                System.out.println("("+compliment+ ","+num+")");
            }

            map.put(num,1);
        }


    }
}
