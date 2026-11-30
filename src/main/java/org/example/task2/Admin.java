package org.example.task2;

public class Admin extends User {

    public void deleteUser(String userName){
        if (userName.length() > 0)  {
            System.out.println("User Deleted: " + userName);
        } else {
            System.out.println("Invalid Username");
        }
    }
}
