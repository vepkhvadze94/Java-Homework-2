package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args)
    {
        System.out.println("___Task 1 ___");
         /*
5. In the Main class, create two different org.example.User objects, assign their values using setter methods,
 and call the validateUser() method for both.*/


        User user1 = new User();
        user1.setUsername("Anushky");
        user1.setPassword("Anushky1994");
        user1.setAge(32);
        user1.validateUser();


        User user2 = new User();
        user2.setUsername("Mary");
        user2.setPassword("");
        user2.setAge(26);
        user2.validateUser();










    }
}