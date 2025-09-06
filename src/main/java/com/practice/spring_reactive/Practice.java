package com.practice.spring_reactive;
import java.util.*;
import java.util.stream.Collectors;

class A{
    public String print(String message){
        message= "test";
        return message;
    }
    public int print(int i){
        i=10;
        return i;
    }
}

class Employee{
    private int id;
    private String name;
    private double salary;

    public Employee(double salary, String name, int id) {
        this.salary = salary;
        this.name = name;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public Employee() {
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary='" + salary + '\'' +
                '}';
    }
}
public class Practice {

    public static void main(String[] args) {
        A obj = new A();
        System.out.println(obj.print(10));
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        int sum = list.stream()
                      .filter(e -> e % 2 == 0)
                      .mapToInt(e -> (e * 5))
                      .sum();

        System.out.println(sum);

        String str = "that mountain has a red fox";

        Map<String, Long> vowelCountMap = Arrays.stream(str.split("\\s"))
                                                .collect(Collectors.toMap(
                                                word -> word,
                                                word -> word.chars()
                                                                    .mapToObj(c -> (char) c)
                                                                    .filter(c -> "aeiouAEIOU".indexOf(c) >= 0)
                                                                    .count()
                ));
        vowelCountMap.forEach((word,count)->
              System.out.println(word+"->"+count));

        List<Employee> employees = Arrays.asList(
                new Employee(12000,"drake",1),
                new Employee(24000,"rocky",2),
                new Employee(34000,"parker",3)
        );

        Employee employee = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .skip(1)
                .findFirst()
                .get();

        System.out.println(employee.getId()+" : "+employee.getName()+" : "+employee.getSalary());

//        Arrays.stream(str.toCharArray()).collect(Collectors.groupingBy())


    }
//    private int vowelCount(String word){
//        char[] charList = word.toCharArray();
//
//        for(int i=0; i<word.length();i++) {
//            if (char[i]=='a' || char[i]=='e'|| char[i]=='i'|| char[i]=='o'|| char[i]=='u')
//        }
//    }


}
