package TaskCli;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        User[] users = new User[4];
        User currentUser = null;

        while (true) {
            System.out.println("====== Welcome To Task Manager =====");
            System.out.print("Enter Your name: ");
            String name = sc.nextLine();
            boolean isUserExist=false;
            int pos=0;
            for (int i = 0; i <users.length ; i++) {
                if(users[i]==null){
                    continue;
                }
                if (name.equals(users[i].getName())){
                    isUserExist=true;
                    pos=i;

                }
                if (users[i].getName().equals(name)){
                    isUserExist=true;
                    pos=i;
                    break;
                }
            }
            if(isUserExist !=true) {
                currentUser = new User(name);
                for (int i = 0; i < users.length; i++) {
                    if(users[i]==null){
                        users[i]=currentUser;
                        break;
                    }

                }
            }
            if(isUserExist == true){
                currentUser=users[pos];
                System.out.println("User is already Exist! ");
            }
            boolean taskFlag = false;
            while (!taskFlag) {

                System.out.println("Enter the Options");
                System.out.println("1.(+) Add Task");
                System.out.println("2.Show All Task");
                System.out.println("5.(X) Exit");
                String option = sc.nextLine();

                if (option.equals("1") || option.equals("+")) {
                    System.out.println("Add the Description");
                    String description = sc.nextLine();
                    Task task = new Task(description);
                    for (int i = 0; i < currentUser.getTaskArray().length; i++) {
                        if (currentUser.getTaskArray()[i] == null) {
                            currentUser.getTaskArray()[i] = task;
                            System.out.println(currentUser.getTaskArray()[i].getDescription());
                            break;
                        }
                    }
                    System.out.println("Task is created ");
                }
                if(option.equals("2")){
                    System.out.println("List of Available Tasks");
                    for (int i = 0; i < currentUser.getTaskArray().length; i++) {
                        if(currentUser.getTaskArray()[i]!=null){
                            System.out.print(i+1+ ". ");
                            System.out.println(currentUser.getTaskArray()[i].getDescription());
                        }
                    }
                }
                if(option.equals("3")){

                }if(option.equals("4")){

                }
                if (option.equals("5") || option.equals("X")) {
                    System.out.println("You Exit ");
                    taskFlag = true;
                }

            }


        }
    }
}
