package Inherritance;

public class admin extends developer {
    public void delete(){
        System.out.println("Admin can delete");
        super.read();
    }
    public void read(){
        System.out.println("Admin read");
    }
}
