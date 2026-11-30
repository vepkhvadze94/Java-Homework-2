package org.example;
/*Create a org.example.User class with the following fields:
- username → String - password → String - age → int
Requirements: 1. All three fields must be private. 2. Create a setter method for each field.
3. Create a validateUser() method that checks: - The username is not empty. - The password contains at least 8 characters.
- The age is 18 or older.
4. If all three conditions are met, print "User validation passed". Otherwise, print "User validation failed".
5. In the Main class, create two different org.example.User objects, assign their values using setter methods,
and call the validateUser() method for both.*/

public class User {
    private String username;
    private String password;
    private int age;

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void validateUser() {
        if (username.length() > 0) {
            if (password.length() >= 8) {if (age >= 18) {
                    System.out.println( "User "  + username + " passed validation");
                }
                else {System.out.println("User "  + username + " failed validation");}
            }
            else {System.out.println("User "  + username + " failed validation");
            }
        } else {System.out.println("User "  + username + " failed validation");
        }
    }
}