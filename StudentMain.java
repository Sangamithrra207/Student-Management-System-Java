import java.util.Scanner;

class StudentMain{

    void displayMethods(){
        System.out.println("1.Add Student");
        System.out.println("2.Search Student");
        System.out.println("3.Update Student");
        System.out.println("4.Delete Student");
        System.out.println("5.Display Students");
        System.out.println("6.Exit");
    }
    public static void main(String[]args){
        StudentMain student = new StudentMain();
        Scanner scan = new Scanner(System.in);
        StudentManager std1 = new StudentManager();

        while(true){
        student.displayMethods();
        System.out.println("Select your choice: ");
        int choice = scan.nextInt();

        switch(choice){
        case 1:

            System.out.println("Enter student id:");
            int id2 = scan.nextInt();

            System.out.println("Enter student age:");
            int age2 = scan.nextInt();

            scan.nextLine();

             System.out.println("Enter student name:");
            String name2 = scan.nextLine();

            System.out.println("Enter student dept:");
            String dept2 = scan.nextLine();

            Student stu3 = new Student(id2, name2, age2, dept2);

            std1.addStudent(stu3);

            System.out.println("Student added successfully!");
          
            break;
        
        case 2 :
            System.out.println("Enter Student Id:");
            int id = scan.nextInt();
            std1.searchStudent(id);
            break;

        case 3 :
            System.out.println("Enter student id:");
            int id3 = scan.nextInt();

            System.out.println("Enter student age:");
            int age3 = scan.nextInt();

            scan.nextLine();

            System.out.println("Enter student dept:");
            String dept3 = scan.nextLine();

            std1.updateStudent(id3, age3, dept3);
            break;
        
        case 4 :
            System.out.println("Enter Student Id for deleting:");
            int id1 = scan.nextInt();
            std1.deleteStudent(id1);
            break;

        case 5 :
            std1.viewStudents();
            break;

        case 6 :
            return;
        
        default:
        System.out.println("Invalid choice!");

        }
        }
    }
}