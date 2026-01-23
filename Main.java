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
                try {
                    System.out.println("Enter your choice");
                    choice = new Integer(scanner.nextLine());

                    if (choice == 1) {
                        boolean theAddWantTOExecute = true;
                        while (theAddWantTOExecute == true) {
                            try {
                                System.out.println("If you wish to go to the main menu, type exit.");
                                boolean check = Main.checkDescription(currentUsername);//the static method does not need the object to executed so we want to say what is the dataTyp then only the method get contract
                                if (check) {
                                    System.out.println("The file is empty");//from the boolean value which get for the checkDescription()  if and else is executing
                                }
                                System.out.println("Enter the Title");
                                String title = scanner.nextLine();
                                if (title.equals("exit")) {
                                    throw new Exception();
                                }
                                System.out.println("Do you want to ADD Description");
                                System.out.println("1.Yes");
                                System.out.println("2.No");
                                System.out.println("Enter your  requirement :");
                                String requirementForAddDescription = scanner.nextLine();
                                if (requirementForAddDescription.equals("exit")) {
                                    throw new Exception();
                                }
                                if (requirementForAddDescription.equals("1")) {
                                    System.out.println("Enter your Description");
                                    String description = scanner.nextLine();
                                    if (description.equals("exit")) {
                                        throw new Exception();
                                    }
                                    Main.creatingTheTaskObject(title, description, currentUsername);

                                } else if (requirementForAddDescription.equals("2")) {
                                    Main.creatingTheTaskObject(title, null, currentUsername);
                                } else {
                                    System.out.println("Your input for required Description is invalided,pls enter the crt otp ");
                                }

                            } catch (Exception e) {
                                System.out.println("Successfully Exit From The ADD Task");
                                theAddWantTOExecute = false;
                            }
                        }


                    } else if (choice == 2) {
                        boolean theListWantToExecute = true;
                        while (theListWantToExecute == true) {
                            try {
                                System.out.println("If you wish to go to the main menu, type exit.");
                                System.out.println("1.List All the task");
                                System.out.println("2.List ALL the Title");
                                System.out.println("3.List All The TO DO");
                                System.out.println("4.List ALL the In Progress");
                                System.out.println("5.List All the Done");
                                System.out.println("Enter the choice Which one you want to display");
                                String choiceList = scanner.nextLine();
                                if (choiceList.equals("exit")) {
                                    throw new Exception();
                                }
                                if (choiceList.equals("1")) {
                                    boolean check = Main.checkDescription(currentUsername);
                                    if (check) {
                                        System.out.println("The file is empty");
                                    }
                                } else if (choiceList.equals("2")) {
                                    boolean thereIsNoTitle = true;
                                    for (int i = 0; i < currentUsername.getTasks().length; i++) {
                                        if (currentUsername.getTasks()[i] != null) {
                                            System.out.print(i + 1);
                                            System.out.print(" .");
                                            System.out.println(currentUsername.getTasks()[i].getTitle());
                                            thereIsNoTitle = false;
                                        }
                                        if (currentUsername.getTasks()[i] == null) {
                                            continue;
                                        }
                                    }
                                    if (thereIsNoTitle) {
                                        System.out.println("The Title is Empty");
                                    }
                                } else if (choiceList.equals("3")) {
                                    Main.printStatus(currentUsername,"To Do","The (TO DO) Status task is empty");
                                } else if (choiceList.equals("4")) {
                                    Main.printStatus(currentUsername,"In progress","The (In progress) Status task is empty");
                                } else if (choiceList.equals("5")) {
                                    Main.printStatus(currentUsername,"Done","The (Done) Status task is empty");
                                } else {
                                    System.out.println("Your Choice For list is Invalided");
                                }

                            } catch (Exception e) {
                                System.out.println("Successfully Exit From The LIST Task");
                                theListWantToExecute = false;
                            }
                        }
                    } else if (choice == 3) {
                                boolean check = Main.checkDescription(currentUsername);
                                if (check) {
                                    System.out.println("The file is empty");
                                } else {
                                    boolean thereUpdateWantToExecute = true;
                                    while (thereUpdateWantToExecute == true) {
                                        try {
                                    int valueForUpdate = Main.getTheChoice("Enter your Choice for Update:", currentUsername, scanner);
                                    if (valueForUpdate == -1) {
                                        System.out.println("There is no value Update");
                                    }
                                    if (valueForUpdate == -2) {
                                        System.out.println("Your place value for Update is invalided");
                                    }
                                    if (valueForUpdate != -1 && valueForUpdate != -2) {
                                        if (valueForUpdate != -3) {
                                            System.out.println("Which One you Want to Update?");
                                            System.out.println("1.Title");
                                            System.out.println("2.Description");
                                            System.out.println("3.Status");
                                            System.out.println("Enter your Choice which one you want to Update:");
                                            String choiceForUpdate = scanner.nextLine();
                                            if (choiceForUpdate.equals("exit")) {
                                                throw new Exception();
                                            }
                                            if (choiceForUpdate.equals("1")) {
                                                System.out.println("Enter your update Title");
                                                String updateTitle = scanner.nextLine();
                                                if (updateTitle.equals("exit")) {
                                                    throw new Exception();
                                                }
                                                currentUsername.getTasks()[valueForUpdate - 1].setTitle(updateTitle);
                                            } else if (choiceForUpdate.equals("2")) {
                                                System.out.println("Enter your update description");
                                                String updateDescription = scanner.nextLine();
                                                if (updateDescription.equals("exit")) {
                                                    throw new Exception();
                                                }
                                                currentUsername.getTasks()[valueForUpdate - 1].setDescription(updateDescription);
                                            } else if (choiceForUpdate.equals("3")) {
                                                Main.printTheStatus();
                                                System.out.println("Enter Your update Status");
                                                String choiceForUpdateStatus = scanner.nextLine();
                                                if (choiceForUpdateStatus.equals("exit")) {
                                                    throw new Exception();
                                                }
                                                if (choiceForUpdateStatus.equals("1")) {
                                                    currentUsername.getTasks()[valueForUpdate - 1].setStatus("To DO");
                                                } else if (choiceForUpdateStatus.equals("2")) {
                                                    currentUsername.getTasks()[valueForUpdate - 1].setStatus("In progress");
                                                } else if (choiceForUpdateStatus.equals("3")) {
                                                    currentUsername.getTasks()[valueForUpdate - 1].setStatus("Done");
                                                } else {
                                                    System.out.println("Invalided Input For update Status");
                                                }
                                            } else {
                                                System.out.println("Invalided Input For update");
                                            }
                                        }
                                        }

                                    }catch(Exception e){
                                            System.out.println("Successfully Exit From The Update");
                                            thereUpdateWantToExecute = false;
                                        }
                                }
                            }
                }



                else if (choice == 4) {
                                boolean check = Main.checkDescription(currentUsername);
                                if (check) {
                                    System.out.println("The file is empty");
                                } else {
                                    boolean theDeleteWantToExecute = true;

                                    while (theDeleteWantToExecute==true) {
                                    int valueForDeleteTask = 0;
                                    try {
                                        valueForDeleteTask = Main.getTheChoice("Enter your choice for delete Task", currentUsername, scanner);
                                    } catch (Exception e) {
                                        System.out.println("Successfully Exit From The Delete");
                                        theDeleteWantToExecute = false;
                                    }
                                    if (valueForDeleteTask == -1) {
                                        System.out.println("There is no value delete");
                                    }
                                    if (valueForDeleteTask == -2) {
                                        System.out.println("Your place value for delete is invalided");
                                    }
                                    if (valueForDeleteTask != -1 && valueForDeleteTask != -2) {
                                        if (valueForDeleteTask != -3) {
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
                                    }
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
                    }
                }
                    else {
                    System.out.println("Invalid Choice,pls enter the crt choice");
                }
                } catch (Exception e) {
                    System.out.println("Invalid Input,Pls enter the valid Input");
                }
            }
        }
    }



    public static boolean checkDescription(User userAddress) {//this is the similar method for add,update,list and  delete// this is the static method so this method does not need the object
        boolean thereIsNoAnyValue = true;
        for (int i = 0; i < userAddress.getTasks().length; i++) {
            if (userAddress.getTasks()[i] != null) {
                System.out.println("********************");
                System.out.print(i + 1);
                System.out.print(".");
                String title =userAddress.getTasks()[i].getTitle();
                System.out.print("Title:");
                System.out.println(title);
               String description =userAddress.getTasks()[i].getDescription();
                System.out.print(" Description:");
                System.out.println(description);
                System.out.print(" Status:");
                System.out.println(userAddress.getTasks()[i].getStatus());
                System.out.println("********************");
                thereIsNoAnyValue = false;
            }
            if (userAddress.getTasks()[i] == null) {
                continue;
            }
        }
        return thereIsNoAnyValue;
    }

    public static int getTheChoice(String printStatement, User currentUser, Scanner sc) throws Exception{
        System.out.println(printStatement);
        String value=sc.nextLine();
        if(value.equals("exit")){
            throw new Exception();
        }
        try {
            Integer choiceToUpdateAndDeleteDescription = new Integer(value);
            if (choiceToUpdateAndDeleteDescription < currentUser.getTasks().length) {
                if (currentUser.getTasks()[choiceToUpdateAndDeleteDescription - 1] != null) {
                    return choiceToUpdateAndDeleteDescription;
                } else {
                    return -1;
                }
            } else {
                return -2;
            }
        } catch (Exception e) {
            System.out.println("Invalided input for make changes");
            return -3;
        }
    }
        public static void printTheStatus(){
            System.out.println("-------STATUS--------");
            System.out.println("1.To Do");
            System.out.println("2.In Progress");
            System.out.println("3.Done");
        }
        public static void creatingTheTaskObject(String title,String description,User currentUsername){
            Task task = new Task(title, description,"To Do");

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
        public static void printStatus(User currentUsername,String status,String printStatement){
            boolean thereIsNoValue = true;
            int count=0;
            for (int i = 0; i < currentUsername.getTasks().length; i++) {
                if (currentUsername.getTasks()[i] != null && currentUsername.getTasks()[i].getStatus().equals(status)) {
                    count++;
                    System.out.println("-------TITLE-------");
                    System.out.print(count);
                    System.out.print(" .");
                    System.out.println(currentUsername.getTasks()[i].getTitle());
                    String description = currentUsername.getTasks()[i].getDescription();
                    System.out.print(" Description:");
                    System.out.println(description);
                    System.out.print(" Status:");
                    System.out.println(currentUsername.getTasks()[i].getStatus());
                    thereIsNoValue = false;
                }
                if (currentUsername.getTasks()[i] == null) {
                    continue;
                }
            }
            if (thereIsNoValue) {
                System.out.println(printStatement);
            }
        }
    }