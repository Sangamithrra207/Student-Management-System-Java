class Student{
    private int id;
    private String name;
    private int age;
    private String dept; 

    public Student(int id, String name, int age, String dept){
    this.id = id;
    this.name = name;
    this.age = age;
    this.dept = dept; 
    }

    void displayStudents(){
        System.out.println(id);
        System.out.println(name);
        System.out.println(age);
        System.out.println(dept);
    }

    int getid(){
        return id;
    }

    String getname(){
        return name;
    } 
    
    int getage(){
        return age;
    }
    
    String getdept(){
        return dept;
    }

        void setid(int id){
        this.id = id ;
        }  

        void setage(int age){
        this.age = age ;
        } 

        void setdept(String dept){
        this.dept = dept ;
        } 

        void setname(String name){
        this.name = name ;
        } 
}