package classes;

public class classesExample {
    String Student_name;
    int Student_marks;
    int Student_age;

    classesExample(String Student_name , int Student_marks,int Student_age ){
        this.Student_name = Student_name;
        this.Student_age = Student_age;
        this.Student_marks = Student_marks;
    }

    void data(){
        System.out.println(Student_name + Student_marks);
    }

    classesExample Rishi_data = new classesExample("Rishi" , 96 , 14);
    classesExample Yathin_data = new classesExample("Yathin" , 96 , 14);

    public static void main(String args[]){
        classesExample laddu_data = new classesExample("laddu" , 76 , 14);

        laddu_data.data();

    }
}
