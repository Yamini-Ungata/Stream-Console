package org.example;
import java.util.*;
import java.util.stream.Collectors;
class Main{
    public static void topPlacedListT1(ArrayList<Student> al){
        System.out.println("Top Candidates List");
        List<String> res=al.stream()
                .filter(s->s.isPlaced() && s.getCgpa()>8.5)
                .sorted(Comparator.comparingDouble(Student::getCgpa).reversed())
                .map(s->s.getName()+" ("+s.getCgpa()+")")
                .toList();
        System.out.println(res);


    }
    public static void uniqueBranches(ArrayList<Student> al){
        System.out.println("Branches List");
        List<String> branches=al.stream()
                .map(Student::getBranch)
                .distinct()
                .sorted()
                .toList();
        System.out.println(branches);

    }
    public static void averageCgpaOfPlaced(ArrayList<Student> al){
        System.out.println("Average CGPA of placed candidates list");
        double avg=al.stream()
                .filter(Student::isPlaced)
                .mapToDouble(Student::getCgpa)
                .average().orElse(0);
        System.out.println(avg);


    }
    public static void groupingByBranchList(ArrayList<Student> al){
        System.out.println("Grouped Data of Students by Branch");
        Map<String,Long> mp=al.stream()
                .collect(Collectors.groupingBy(Student::getBranch,Collectors.counting()));
        for(String s:mp.keySet()){
            System.out.println(s+" : "+mp.get(s)+" students");
        }
    }
    public static void groupingByPlacementList(ArrayList<Student> al){
        System.out.println("Grouped Data of Students by Placement");
        Map<Boolean,List<Student>> mp=al.stream()
                .collect(Collectors.partitioningBy(Student::isPlaced));
        for(Boolean s:mp.keySet()){
            System.out.print(s+" : ");
            for(Student s1:mp.get(s)){
                System.out.print(s1.getName()+" ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        ArrayList<Student> al=new ArrayList<>();
        al.add(new Student(1, "Ananya", "CSE", 9.2, true));
        al.add(new Student(2, "Karthik", "ECE", 7.8, false));
        al.add(new Student(3, "Meghana", "CSE", 8.9, true));
        al.add(new Student(4, "Rohit", "MECH", 7.4, false));
        al.add(new Student(5, "Sneha", "IT", 9.5, true));
        al.add(new Student(6, "Vikram", "ECE", 8.4, true));
        topPlacedListT1(al);
        uniqueBranches(al);
        averageCgpaOfPlaced(al);
        groupingByBranchList(al);
        groupingByPlacementList(al);


    }
}