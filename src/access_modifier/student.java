package access_modifier;

public class student {
    public int Maths = 9;
    public student(){
        this.Maths = 10;
    }
    public static void main(String args[]){
         student s = new student();
            System.out.print(s.Maths);

    }

}

