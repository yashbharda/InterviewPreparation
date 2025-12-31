import java.util.*;
import java.util.stream.Collectors;

class Employee{
    static int count=1;
    final String id;
    String name;
    String departmnet;
    double salary;

    public Employee(String name, String departmnet, double salary) {
        this.id = "EMP"+String.format("%03d",count++);
        this.name = name;
        this.departmnet = departmnet;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", departmnet='" + departmnet + '\'' +
                ", salary=" + salary +
                '}';
    }
}

public class Stream {
    public static void main(String[] args) {

        List<Employee> emp=new ArrayList<>(Arrays.asList(
                new Employee("Yash","HR",20000),
                new Employee("Satiyo","Finance",70000),
                new Employee("Vishal","HR",50000),
                new Employee("Modi","MD",30000),
                new Employee("Raju","It",90000),
                new Employee("Yashvi","It",100000)));


        System.out.println("Employee salary greter than 50000:");
        emp.stream().filter(e->e.salary>50000).forEach(e-> System.out.println(e));

        System.out.println();

        System.out.println("Get a list of names of employees from the \"IT\" department:");
        emp.stream().filter(e->e.departmnet.equalsIgnoreCase("IT")).forEach(e-> System.out.println(e.name));

        System.out.println();

        System.out.println("Find the employee with the highest salary:");
        Employee maxSalary = emp.stream().max((e1,e2)->Double.compare(e1.salary, e2.salary)).get();
        if(maxSalary!=null){
            System.out.println(maxSalary);
        }
        else {
            System.out.println("Not Employee found:");
        }

        System.out.println();

        System.out.println("Second Highest salary:");
     //   emp.stream().max((e1,e2)->Double.compare(e1.salary, e2.salary)).get();
        Employee secondHigest = emp.stream().sorted((e1, e2) -> Double.compare(e2.salary, e1.salary)).skip(1).findFirst().orElse(null);
        System.out.println(secondHigest);

        System.out.println();

        System.out.println("Count the number of employees in each department:");
        Map<String, Long> deptCount = emp.stream().collect(Collectors.groupingBy(e -> e.departmnet, Collectors.counting()));
        deptCount.forEach((dept,count)-> System.out.println(dept +":"+ count));
        //System.out.println(deptCount);

        System.out.println();

        System.out.println("Sort the employees by salary in descending order:");
        emp.stream().sorted((e1,e2)->Double.compare(e2.salary, e1.salary)).forEach(System.out::println);

        System.out.println();

        System.out.println("Calculate the average salary of all employees:");
        Double cal = emp.stream().collect(Collectors.averagingDouble(e1 -> e1.salary));
        System.out.println(cal);

        System.out.println();
        System.out.println("Smallest Salary:");
        Employee smallestSal = emp.stream().min((e1, e2) -> Double.compare(e1.salary, e2.salary)).get();
        System.out.println(smallestSal);

        System.out.println();
        System.out.println("Second Smallest:");
        Employee secondSmallest = emp.stream().sorted((e1, e2) -> Double.compare(e1.salary, e2.salary)).skip(1).findFirst().orElse(null);
        System.out.println(secondSmallest);

        System.out.println();
        System.out.println("Employee name start with Y:");
        emp.stream().filter(e1->e1.name.toLowerCase().startsWith("y")).forEach(System.out::println);

        System.out.println();
        System.out.println("Get a list of unique department names.:");
        emp.stream().map(e1->e1.departmnet).distinct().forEach(System.out::println);

        System.out.println();
        System.out.println("Count how many employees have a salary between 40,000 and 70,000:");
        long count = emp.stream().filter(e1 -> e1.salary >= 40000 && e1.salary < 70000).count();
        System.out.println(count);

        System.out.println();
        System.out.println("Sort employees alphabetically by name.");
        emp.stream().sorted(Comparator.comparing(e->e.name)).forEach(System.out::println);

        System.out.println();
        System.out.println("Check whether all employees have salary greater than 30,000:");
        emp.stream().filter(e1->e1.salary>30000).forEach(System.out::println);

        System.out.println();
        System.out.println("Find any employee who works in the “HR” department.");
        emp.stream().filter(e1->e1.departmnet.equalsIgnoreCase("HR")).forEach(System.out::println);

        System.out.println();
        System.out.println("Increase salary of all IT employees by 10% (use map).");
        //emp.stream().map(e1->e1.salary*10/100).forEach(System.out::println);
        emp.stream().filter(e->e.departmnet.equalsIgnoreCase("IT")).map(e1->{e1.salary=e1.salary*1.10; return e1;}).forEach(System.out::println);

        System.out.println();
        System.out.println("Convert employee list into a Map (key = id, value = name).");
        Map<String, String> map=emp.stream().collect(Collectors.toMap(e->e.id, e->e.name));
        System.out.println(map);

        System.out.println();
        System.out.println("Join all employee names into one comma-separated String.");
        String collect = emp.stream().map(e -> e.name).collect(Collectors.joining(", "));
        System.out.println(collect);
    }
}
