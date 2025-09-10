public class StudentInfo { 
    String name;
    String studentnumber;
    String course;

    public StudentInfo(String name, String studentnumber,String course){
        this.name= name;
        this.studentnumber= studentnumber;
        this.course = course;
    }
    public void displayInfo(){
        System.out.println( "Course : " + course);
    }
    public static  void main(String[ ] args){
        StudentInfo  student1= new  StudentInfo("Shanine   Lyka   sazon","12353231","BSIT");
        student1.displayInfo();
    }
}
    

