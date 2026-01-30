package Interface;

public class apple implements laptop{

    @Override
    public void copy() {
        System.out.println("copy the code ");
    }

    @Override
    public void paste() {
        System.out.println("paste the code ");
    }

    @Override
    public void cut() {

    }

    @Override
    public void keyboard() {

    }

    @Override
    public void security(){

    }

    public static void main(String[] args){
        laptop.audio();
    }
}
