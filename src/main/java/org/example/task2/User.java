package org.example.task2;

public class User {

        protected String userName;
        protected String email;

        public void  setuserName(String userName) {
            this.userName = userName;
        }
        public void  setemail(String email) {
            this.email = email;
        }

    public void displayUserInfo() {
        System.out.println("User Name: " + userName + ", Email: " + email);
    }





}
