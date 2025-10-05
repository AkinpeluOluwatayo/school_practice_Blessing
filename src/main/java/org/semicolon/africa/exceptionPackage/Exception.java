package main.java.org.semicolon.africa.exceptionPackage;

import main.java.org.semicolon.africa.model.Student;

public class Exception {
   public void nameException(String name){
       if (!name.matches("[a-zA-Z]+")) throw new ExceptionClass("Invalid name!");
    }
    public void ageException(int age){
       if (age < 0 || age > 45) throw new ExceptionClass("Invalid age!");
    }
    public void genderException(String gender){
       if (gender.matches("[a-zA-Z]+")) throw new ExceptionClass("Invalid gender!");
    }
}
