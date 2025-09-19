package RC.chatapp;
import java.util.Scanner;
/**
 *
 * @author RC Ntokozo Magagula
 */
public class ChatApp {
    
  //Declare variables 
     static String newUsername;
     static String newPassword;
     static String username;
     static String password;
     static String cellphone;
     
    public static void main(String[] args) {  //main method
        Login log = new Login();
        Scanner ntokozo = new Scanner(System.in);
       
        // Prompting user to enter their name
        System.out.println("Please enter your name");
        String name =  ntokozo.nextLine();
        System.out.println("Please enter your surname");
        String surname =  ntokozo.nextLine();
       
        // Prompting user to enter login credentials
        System.out.println("Please enter your username");
          username =  ntokozo.nextLine();
         System.out.println("Please enter your password");
          password =  ntokozo.nextLine();
         System.out.println("Please enter your cellphone number");
         cellphone = ntokozo.nextLine();
       
        //Checking if right login credentials were used
        if(log.checkUsername(username)&& log.checkPasswordComplexity(password)){
       System.out.println(log.registerUSER(username, password,cellphone));
       System.out.println("Please re-enter the username you logged in with");
       newUsername = ntokozo.nextLine();        
       System.out.println("Please re-enter the password you logged in with");
       newPassword = ntokozo.nextLine();
       
       System.out.println(log.returnLoginStatus(username, password, newPassword, newUsername));
       System.out.println("Welcome"+" "+ name + " " + surname + " "+"you have been logged back in !");
    }
   }
}
