public class Student {
    String name;
    int rollNumber;
    int age;
    int height;

   // public Student(String name,int rollNumber,int age,int height){
   public Student(String name,int age){
        this.name=name;
        this.age=age;
       // this.rollNumber=rollNumber;
       // this.height=height;
    }
    public void displayData(){
       System.out.println("Student: "+name+" age: "+age);
    }

}
