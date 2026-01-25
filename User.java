public class User implements UserInterface {
    private String userName;
    private TaskInterface[] tasks = new TaskInterface[10];

    public User(String userName) {
        this.userName = userName;
    }

    public String getUserName() {
        return userName;
    }

    public TaskInterface[] getTasks() {
        return tasks;
    }
}