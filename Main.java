import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        User[] existingUser = new User[5];

        while (true) {//all user
            System.out.println("Welcome to the Task Tracker system!!");
            System.out.println("Enter your name:");
            String userName = scanner.nextLine();
            boolean thereIsAnyExistingUser = false;
            User currentUsername = null;
            for (int i = 0; i < existingUser.length; i++) {
                if (existingUser[i] != null) {
                    if (existingUser[i].getUserName().equals(userName)) {
                        System.out.println("Welcome back!!");
                        currentUsername = existingUser[i];
                        thereIsAnyExistingUser = true;
                        break;
                    }
                }
                if (existingUser[i] == null) {
                    continue;
                }
            }
            if (!thereIsAnyExistingUser) {
                currentUsername = new User(userName);
            }

            Integer choice = 0;
            while (choice != 5) {//one user
                System.out.println("What all you can do with me!!");
                System.out.println("1.Add Task");
                System.out.println("2.List of all Task");
                System.out.println("3.Update");
                System.out.println("4.Delete");
                System.out.println("5.Exit");
                System.out.println("Enter your choice");
                choice = new Integer(scanner.nextLine());
                if (choice == 1) {
                    boolean check = Main.checkDescription(currentUsername);//the static method does not need the object to executed so we want to say what is the dataTyp then only the method get contract
                    if (check) {
                        System.out.println("The file is empty");//from the boolean value which get for the checkDescription()  if and else is executing
                    }
                    System.out.println("Enter the Description");
                    String description = scanner.nextLine();
                       Main.printTheStatus();
                        System.out.println("Enter your Choice For Add Status:");
                        Integer choiceStatus = new Integer(scanner.nextLine());
                        if (choiceStatus == 1) {
                            Main.addTheStatus(description,"To DO",currentUsername);
                        } else if (choiceStatus == 2) {
                            Main.addTheStatus(description,"In Progress",currentUsername);
                        } else if (choiceStatus == 3) {
                            Main.addTheStatus(description,"Done",currentUsername);
                        } else {
                            System.out.println("Your Input is Invalided");
                        }
                }
                else if (choice == 2) {
                    boolean check = Main.checkDescription(currentUsername);
                    if (check) {
                        System.out.println("The file is empty");
                    }
                }
                else if (choice == 3) {
                    boolean check = Main.checkDescription(currentUsername);
                    if (check) {
                        System.out.println("The file is empty");
                    } else {
                            try {
                                int valueForUpdate = Main.getTheChoice("Enter your Choice for Update:", currentUsername, scanner);
                                if (valueForUpdate == -2) {
                                    System.out.println("Enter the Validated Input");
                                }
                                if (valueForUpdate == -1) {
                                    System.out.println("There is no value for update,you can able to stored the description in your choice");
                                } else {
                                    System.out.println("Which One you Want to Update?");
                                    System.out.println("1.Description");
                                    System.out.println("2.Status");
                                    System.out.println("Enter your Choice which one you want to Update:");
                                    Integer choiceForUpdate=new Integer(scanner.nextLine());
                                    if(choiceForUpdate==1){
                                    System.out.println("Enter your update description");
                                    String updateDescription = scanner.nextLine();
                                    currentUsername.getTasks()[valueForUpdate - 1].setDescription(updateDescription);
                                } else if (choiceForUpdate==2) {
                                       Main.printTheStatus();
                                        System.out.println("Enter Your update Status");
                                        Integer choiceForUpdateStatus=new Integer(scanner.nextLine());
                                        if(choiceForUpdateStatus==1){
                                            currentUsername.getTasks()[valueForUpdate-1].setStatus("To DO");
                                        } else if (choiceForUpdateStatus==2) {
                                            currentUsername.getTasks()[valueForUpdate-1].setStatus("In progress");
                                        } else if (choiceForUpdateStatus==3) {
                                            currentUsername.getTasks()[valueForUpdate-1].setStatus("Done");
                                        }
                                        else {
                                            System.out.println("Invalided Input For update Status");
                                        }
                                    }
                                    else {
                                        System.out.println("Invalided Input For update");
                                    }

                                }
                            } catch (Exception e) {
                                System.out.println("Invalided Input ");
                                continue;
                            }

                        }
                    }



                else if (choice == 4) {
                    boolean check = Main.checkDescription(currentUsername);
                    if (check) {
                        System.out.println("The file is empty");
                    } else {
                            try {
                                int valueForDeleteTask = Main.getTheChoice("Enter your choice for delete Task", currentUsername, scanner);
                                if (valueForDeleteTask == -1) {
                                    System.out.println("There is no value update");
                                }
                                if (valueForDeleteTask == -2) {
                                    System.out.println("Your place value for Update is invalided");
                                } else {
                                    currentUsername.getTasks()[valueForDeleteTask - 1] = null;
                                    //Swap logic
                                    for (int i = 0; i < currentUsername.getTasks().length; i++) {
                                        if (currentUsername.getTasks()[i] != null) {
                                            continue;
                                        }
                                        if (currentUsername.getTasks()[i] == null) {
                                            for (int j = i + 1; j < currentUsername.getTasks().length; j++) {//i=swap;
                                                Task swap = currentUsername.getTasks()[i];
                                                currentUsername.getTasks()[i] = currentUsername.getTasks()[j];
                                                currentUsername.getTasks()[j] = swap;
                                                break;
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                System.out.println("Invalided Input");
                                continue;
                            }
                        }


                    } else if (choice == 5) {
                    boolean isAllReadyExising = false;
                    for (int i = 0; i < existingUser.length; i++) {
                        if (existingUser[i] != null) {
                            if (existingUser[i].getUserName().equals(currentUsername.getUserName())) {
                                isAllReadyExising = true;
                                break;
                            }
                        }
                    }
                    if (!isAllReadyExising) {
                        for (int i = 0; i < existingUser.length; i++) {
                            if (existingUser[i] == null) {
                                existingUser[i] = currentUsername;
                                break;
                            }
                        }

                        System.out.println("Thanks for using!!");
                    } else {
                        System.out.println("Invalid Choice,pls enter the crt choice");
                    }
                }
            }
        }
    }



    public static boolean checkDescription(User userAddress) {//this is the similar method for add,update,list and  delete// this is the static method so this method does not need the object
        boolean thereIsNoAnyValue = true;
        for (int i = 0; i < userAddress.getTasks().length; i++) {
            if (userAddress.getTasks()[i] != null) {
                System.out.print(i + 1);
                System.out.print(".");
                System.out.print(userAddress.getTasks()[i].getDescription());
                System.out.print("/Status:");
                System.out.println(userAddress.getTasks()[i].getStatus());
                thereIsNoAnyValue = false;
            }
            if (userAddress.getTasks()[i] == null) {
                continue;
            }
        }
        return thereIsNoAnyValue;
    }

    public static int getTheChoice(String printStatement, User currentUser, Scanner sc) {
        System.out.println(printStatement);
        Integer choiceToUpdateAndDeleteDescription = new Integer(sc.nextLine());
        if (choiceToUpdateAndDeleteDescription < currentUser.getTasks().length) {
            if (currentUser.getTasks()[choiceToUpdateAndDeleteDescription - 1] != null) {
                return choiceToUpdateAndDeleteDescription;
            }
            else {
                return -1;
            }
        }
        else {
            return -2;
        }
    }

        public static void addTheStatus(String description,String status,User currentUsername){
            Task task = new Task(description, status);
            for (int i = 0; i < currentUsername.getTasks().length; i++) {
                if (currentUsername.getTasks()[i] == null) {
                    currentUsername.getTasks()[i] = task;
                    break;
                }
                if (currentUsername.getTasks()[i] != null) {
                    continue;
                }
            }
        }
        public static void printTheStatus(){
            System.out.println("-------STATUS--------");
            System.out.println("1.To Do");
            System.out.println("2.In Progress");
            System.out.println("3.Done");
        }
    }