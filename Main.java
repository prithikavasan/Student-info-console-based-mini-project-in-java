class Student{
    String name;
    String rollno;
    int marks;

    void displayDetails(String name, String rollno, int marks){
        System.err.println();
        System.out.println("Name: "+name);
        System.out.println("RollNo: "+rollno);
        System.out.println("Marks: "+marks);
        System.out.println("-------------------------");
        System.err.println();
    }
}
public class Main{
    public static void main(String[] args){
        Student myStud1 = new Student();
        myStud1.displayDetails("Prithika Sri","23IT103",95);
        Student myStud2 = new Student();
        myStud2.displayDetails("Parthasarathy","23IT091",100);
        Student myStud3 = new Student();
        myStud3.displayDetails("Chandra", "23IT191",100);

    }
}