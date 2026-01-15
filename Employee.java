import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Employee{
    private int id;
    private String name;
    private int age;
    private String gender;

    public static List<Employee> employees;

    public Employee(int id, String name, int age, String gender){
        this.id=id;
        this.name=name;
        this.age=age;
        this.gender=gender;
    }

    public void setId(int id){
        this.id=id;
    }

    public void setName(String name){
        this.name=name;
    }

    public void setAge(int age){
        this.age=age;
    }

    public void setGender(String gender){
        this.gender=gender;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public String getGender(){
        return gender;
    }

    //method to count female employees in org
    public static long countFemales(){
        return employees.stream().filter(e->e.getGender().equalsIgnoreCase("F")).count();
    }

    //method to count both female and male
    public static Map<String, Long> groupByGender(){
        //return employees.stream().collect(Collectors.groupingBy(Employee::getGender,Collectors.counting()));
        return employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
    }


    public static void main(String[] args){
        employees = Arrays.asList(new Employee(1, "honey", 18, "F"), new Employee(2, "pradeepthi", 23, "F"), new Employee(3, "rama", 45, "F"), new Employee(4, "narasimha rao", 50, "M"));
        
        System.out.println("count of Female employees in organization:"+countFemales());
        System.out.println("count of Female  and male employees in organization:"+groupByGender());

        
    }



}