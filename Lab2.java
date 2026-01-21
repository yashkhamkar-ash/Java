import java.util.*;
class student {
    String name;
    int rollno;
    float marks;
    int mobileno;
    student() {
        name="Yash";
        rollno=17;
        marks=85.64F;
        mobileno=956789045;

        System.out.println("Name:"+name+"\n"+"Roll no.:"+rollno+"\n"+"Marks:"+marks+"\n"+"Mobile no:"+mobileno);
    }
    student(String name1,int rollno1,float marks1,int mobileno1){
        name = name1;
        rollno = rollno1;
        marks = marks1;
        mobileno = mobileno1;

    }

    void display() {
        System.out.println("We are in Display");
        System.out.println("Name:"+name);
        System.out.println("Roll no.:"+rollno);
        System.out.println("Marks:"+marks);
        System.out.println("Mobile no:"+mobileno);

    }
}
    class studentmain{
    public static void main(String[] args){
        student s = new student();
        student s1 = new student("Sanskar",16,60.2F,87894559);
        s.display();
        s1.display();
    }

}


