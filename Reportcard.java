import java.util.Scanner;
class Reportcard {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //Student Name
        System.out.println("Enter Student Name: ");
        String studentName = input.nextLine();
        //Roll Number
        System.out.println("Enter Roll Number: ");
        String rollNumber = input.nextLine();
        //Subject 1
        System.out.println("Enter Marks for Maths: ");
        double subject1Marks = input.nextDouble();
        //Subject 2
        System.out.println("Enter Marks for Physics: ");
        double subject2Marks = input.nextDouble();
        //Subject 3
        System.out.println("Enter Marks for Computers: ");
        double subject3Marks = input.nextDouble();
        if(subject1Marks < 0 || subject1Marks > 100 || subject2Marks < 0 || subject2Marks > 100 || subject3Marks < 0 || subject3Marks > 100){
            System.out.println("Invalid input values. Please enter valid marks between 0 and 100.");
            return;
        }
        //Calculate Total Marks
        double totalMarks = subject1Marks + subject2Marks + subject3Marks;
       //Marks Percentage
        double percentage = (totalMarks / 300) * 100;
        //Pass or Fail
        if(percentage >= 40){
            System.out.println("Result: Pass");
        } else {
            System.out.println("Result: Fail");
        }
        System.out.println("------Report Card------");
        System.out.println("Student Name: " + studentName);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Maths Marks: " + subject1Marks);
        System.out.println("Physics Marks: " + subject2Marks);
        System.out.println("Computers Marks: " + subject3Marks);
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Result: " + (percentage >= 40 ? "Pass" : "Fail"));
       
    }
    
}
