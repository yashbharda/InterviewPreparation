import java.util.ArrayList;
import java.util.List;

public class CreateArryList {
    public static void main(String[] args) {
        List<String> list=new ArrayList<>();

        list.add("Java");
        list.add("Spring Boot");
        list.add("Microservice");
        list.add("C");
        list.add("JVM");

        //System.out.println(list);
        list.remove(1);
        list.remove("Java");
        //System.out.println(list);

        for (String s:list){
            System.out.println(s);
        }
    }
}
