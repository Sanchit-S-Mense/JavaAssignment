package JavaAssignment;

/*
1. Student Result Management System
A college wants to develop a Student Result Management System to maintain students' academic records.
Develop a Java program to:
Create a Student class with roll number, name, and marks in three subjects.
Calculate total marks, average, and grade.
Display student details along with the result.
Accept details of multiple students and identify the student with the highest average.
 */
import java.util.Scanner;

class Student{
    int rollNo;
    int[] marks = new int[3];
    String name;
    Student(String name, int rollNo, int m1, int m2, int m3){
        this.name = name;
        this.rollNo = rollNo;
        int[] mark = {m1,m2,m3};
        this.marks = mark;
    }

    int getTotal(){
        int total = 0;
        for(int i=0;i<3; i++){
            total += marks[i];
        }
        return total;
    }

    double getAverage(){
        return (double)getTotal()/3;
    }

    char getGrade(){
        double avg = getAverage();
        if(avg > 90){
            return 'A';
        }
        else if(avg>80){
            return 'B';
        }
        else if(avg > 70){
            return 'C';
        }
        else if(avg>50){
            return 'D';
        }
        else{
            return 'F';
        }
    }

    void getResult(){
        System.out.println("==RESULT==");
        System.out.println("Name: "+name);
        System.out.println("Roll number: "+rollNo);
        for (int i=0;i<3; i++){
            System.out.println("Marks for subject"+(i+1)+" : "+marks[i]);
        }
        System.out.println("Total Marks: "+getTotal());
        System.out.printf("Average Marks: %.2f\n",getAverage());
        System.out.println("Final Grade: "+getGrade());
    }
}
public class StudentResultManagement {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n, rollno, m1,m2,m3;
        String name;
        System.out.println("Enter number of students: ");
        n = sc.nextInt();
        Student[] students = new Student[n];
        for(int i=0; i<n; i++){
            System.out.println("Enter name of student"+(i+1)+": ");
            sc.nextLine();
            name = sc.nextLine();
            System.out.print("Enter Roll number of student"+(i+1)+ ": ");
            rollno = sc.nextInt();
            System.out.print("Enter Marks of 3 subjects for student"+(i+1)+": ");
            m1 = sc.nextInt();
            m2 = sc.nextInt();
            m3 = sc.nextInt();
            students[i] = new Student(name, rollno, m1, m2, m3);
        }

        System.out.println("Results");
        double avg = 0;
        int index = 0;
        for(int i=0; i<n; i++){
            Student s = students[i];
            double ind_avg = s.getAverage();
            if(avg > ind_avg){
                avg = ind_avg;
                index = i;
            }
            s.getResult();
        }

        System.out.println("Student with highest average is: ");
        students[index].getResult();
        sc.close();
    }
}
