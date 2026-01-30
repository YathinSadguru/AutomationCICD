package Interface;

public interface laptop {
    public void copy();
    public void paste();
    public void cut();
    public void keyboard();

    default void security(){
        System.out.println("add security");
    }
    static void audio(){
        System.out.println("add security");
    }
}
