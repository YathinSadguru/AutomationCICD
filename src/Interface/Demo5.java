package Interface;

interface UserRepository {
    void saveUser(String name);
}

class DatabaseRepository implements UserRepository {
    public void saveUser(String name) {
        System.out.println("User " + name + " saved to database.");
    }
}

class FileRepository implements UserRepository {
    public void saveUser(String name) {
        System.out.println("User " + name + " saved to file.");
    }
}

class UserService {
    private UserRepository repo;

    UserService(UserRepository repo) {
        this.repo = repo;
    }

    void registerUser(String name) {
        System.out.println("Registering user: " + name);
        repo.saveUser(name);
    }
}

public class Demo5 {
    public static void main(String[] args) {
        UserRepository dbRepo = new DatabaseRepository();
        UserService service = new UserService(dbRepo);
        service.registerUser("Alice");

        UserRepository fileRepo = new FileRepository();
        service = new UserService(fileRepo);
        service.registerUser("Bob");
    }
}