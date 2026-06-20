import java.util.ArrayList;

class StudentManager{

ArrayList <Student> students;

    public StudentManager(){
        students = new ArrayList<>();  // arraylist obj is created
    }

    void addStudent(Student std){
        students.add(std);   
    }

    void viewSudents(){
        for (Student stud : students){
        System.out.println(stud.getid());
        System.out.println(stud.getname());
        System.out.println(stud.getage());
        System.out.println(stud.getdept());
        }
    }

        void searchStudent(int id){
            for(Student stud : students){
                if(id == stud.getid()){
                System.out.print("Student found!");
                stud.displayStudents();
                return;
                }
            }
            System.out.println("Id not found!");
        }   

        void deleteStudent(int id){
            for(Student stud : students){
                if(id == stud.getid()){
                students.remove(stud);
                System.out.println("student deleted");
                return;
                }
            }
            System.out.println("student not found");
        } 

         void updateStudent(int id, int age, String dept){
            for(Student stud : students){
                if(id == stud.getid()){
                // stud.setid();
                stud.setage(age);
                // stud.setname();
                stud.setdept(dept);
                stud.displayStudents();
                System.out.print("Student updated successfully!");
                return;
                }
            }
            System.out.println("Id not found!");
        }

 
}   