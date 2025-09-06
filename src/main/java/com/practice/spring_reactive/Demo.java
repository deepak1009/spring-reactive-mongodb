package com.practice.spring_reactive;

import java.util.*;
import java.util.stream.Collectors;

class Employee1{
    private int id;
    private String name;
    private double salary;
    private String dept;

    public Employee1() {
    }

    public Employee1(int id, String name, double salary, String dept) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.dept = dept;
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

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    @Override
    public String toString() {
        return "Employee1{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                ", dept='" + dept + '\'' +
                '}';
    }

}

public class Demo {
    public static void main(String[] args) {
        List<Employee1> employeeList = Arrays.asList(
                new Employee1(1,"Rocky",23000,"PHP Dev"),
                new Employee1(2,"John",45000,"React Dev"),
                new Employee1(3,"Tom",26000,"PHP Dev"),
                new Employee1(4,"Toby",30000,"React Dev"),
                new Employee1(5,"Ricky",31000,"PHP Dev"),
                new Employee1(6,"Johny",36000,"React Dev"),
                new Employee1(7,"Priya",32000,"Java Dev"),
                new Employee1(8,"Prince",30000,"Java Dev"),
                new Employee1(9,"Rob",27000,"Java Dev"),
                new Employee1(10,"Pooja",34000,"React Dev"),
                new Employee1(11,"Tiyasha",29000,"PHP Dev"),
                new Employee1(12,"Isha",34500,"React Dev")
        );

        //finding the second-highest salaried employee of each dept
        Map<String, Optional<Employee1>> employee1 = employeeList.stream()
                .collect(Collectors.groupingBy(
                        Employee1::getDept,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparingDouble(Employee1::getSalary).reversed())
                                        .skip(1)
                                        .findFirst()
                        )
                ));

        employeeList.stream()
                .collect(Collectors.groupingBy(Employee1::getDept))
                .forEach((key, value) -> System.out.println(key+" : "+value.stream().sorted(Comparator.comparingDouble(Employee1::getSalary)).skip(1).findFirst().get()));
//                .sorted(Comparator.comparingDouble())
//                .skip(1)
//                .findFirst()
//                .get();


//        System.out.println(employee1);

    }
}
