import java.util.Scanner;
public class StudentAverage {

    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter Student Name: ");
String name = sc.nextLine();
System.out.println("Welcome " + name);
System.out.print("Enter Number of Subject: ");
int subjects = sc.nextInt();
int marks[] = new int[subjects];
for(int i = 0; i < subjects; i++) {
	System.out.print("Enter Marks of Subjects " + (i + 1) + ": ");
	marks[i] = sc.nextInt();
}
int total = 0;
for(int i = 0; i < subjects; i++) {
    total = total + marks[i];
}
System.out.println("Total Marks = " + total);
double average = (double) total / subjects;
System.out.println("Average Marks = " + average);
char grade;

if(average >= 90) {
    grade = 'A';
}
else if(average >= 80) {
    grade = 'B';
}
else if(average >= 70) {
    grade = 'C';
}
else if(average >= 60) {
    grade = 'D';
}
else {
    grade = 'F';
}
// Final Result Display
System.out.println("\n===== STUDENT RESULT =====");
System.out.println("Student Name : " + name);
System.out.println("Total Marks  : " + total);
System.out.println("Average      : " + average);
System.out.println("Grade        : " + grade);

sc.close();    }

}