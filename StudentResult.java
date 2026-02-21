import java.util.Scanner;

class Student
{
    int rollNo;
    String name;
    int mark1,mark2,mark3;
    int total;
    double average;
    char grade;

    Student(int rollNo,String name,int mark1,int mark2,int mark3)
    {
        this.rollNo = rollNo;
        this.name = name;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;

        total = mark1 + mark2 + mark3;
        average = total/3.0;

        if(average>=90)
            grade = 'A';
        else if(average>=75)
            grade = 'B';
        else if(average>=60)
            grade = 'C';
        else if(average>=50)
            grade = 'D';
        else
            grade = 'F';
    }

    void display()
    {
        System.out.println("----- STUDENT RESULT -----");
        System.out.println("Roll Number : " + rollNo);
        System.out.println("Name        : " + name);
        System.out.println("Subject 1   : " + mark1);
        System.out.println("Subject 2   : " + mark2);
        System.out.println("Subject 3   : " + mark3);
        System.out.println("Total       : " + total);
        System.out.println("Average     : " + average);
        System.out.println("Grade       : " + grade);
        System.out.println("--------------------------");
    }
}

public class StudentResult
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks in Subject 1: ");
        int m1 = sc.nextInt();

        System.out.print("Enter Marks in Subject 2: ");
        int m2 = sc.nextInt();

        System.out.print("Enter Marks in Subject 3: ");
        int m3 = sc.nextInt();

        Student s = new Student(roll,name,m1,m2,m3);

        s.display();
    }
}
