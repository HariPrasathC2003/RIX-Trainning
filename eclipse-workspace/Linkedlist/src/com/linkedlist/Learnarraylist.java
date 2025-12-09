package com.linkedlist;

import java.util.*;
 
//comparaterExample


class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person [name=" + name + ", age=" + age + "]";
    }
}

class SortByName implements Comparator<Person> {
    @Override
   public int compare(Person o1, Person o2) {
        return o1.getName().compareTo(o2.getName());
    }
}
//    public int compare(Person o1, Person o2) {
//        return Integer.compare(o1.getAge(), o2.getAge());
//    }
//}

//class SortByAge implements Comparator<Person>{
//
//	@Override
//	public int compare(Person o1, Person o2) {
//		// TODO Auto-generated method stub
//		return o1.getAge()-o2.getAge();
//	}
//	
//}

public class Learnarraylist {
    public static void main(String[] args) {
        List<Person> list = new ArrayList<>();
        Person p1 = new Person("Hari", 21);
        Person p2 = new Person("Zap", 25);
        Person p3 = new Person("Mak", 22);

        list.add(p1);
        list.add(p2);
        list.add(p3);

        System.out.println("Before Sorting: " + list);
        Collections.sort(list, new SortByName());
        System.out.println("After Sorting: " + list);
        
    }
}