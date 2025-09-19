package RC.chatapp;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author RC_Student_lab
 */
public class LoginTest {
   
    public LoginTest() {
    }

    /**
     * Test of checkUsername method, of class Login.
     */
    @org.junit.jupiter.api.Test
    public void testCheckUsername() {
        System.out.println("checkUsername");
        String username = "kyl_1";
        Login instance = new Login();
        boolean expResult = true;
        boolean result = instance.checkUsername(username);
        assertEquals(expResult, result);
    }

    /**
     * Test of checkPasswordComplexity method, of class Login.
     */
    @org.junit.jupiter.api.Test
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        String password = "Ch&&sec@ke99!";
        Login instance = new Login();
        boolean expResult = true;
        boolean result = instance.checkPasswordComplexity(password);
       
    }

    /**
     * Test of checkCellphoneNumber method, of class Login.
     */
    @org.junit.jupiter.api.Test
    public void testCheckCellphoneNumber() {
        System.out.println("checkCellphoneNumber");
        String number = "+27258325214";
        Login instance = new Login();
        boolean expResult = true;
        boolean result = instance.checkCellphoneNumber(number);
       
    }

    /**
     * Test of registerUSER method, of class Login.
     */
    @org.junit.jupiter.api.Test
    public void testRegisterUSER() {
        System.out.println("registerUSER");
        String username = "kyl_1";
        String password = "Password@1";
        String number = "+27258325214/+27257325214";
        Login instance = new Login();
        String expResult = "Incorrect number";
        String result = instance.registerUSER(username, password, number);
       
    }

    /**
     * Test of loginUser method, of class Login.
     */
    @org.junit.jupiter.api.Test
    public void testLoginUser() {
        System.out.println("loginUser");
        String username = "pal_1";
        String password = "gemia.89K";
        String newUsername = "pal_k";
        String newPassword = "gemi.L0";
        Login instance = new Login();
        boolean expResult = false;
        boolean result = instance.loginUser(username, password, newUsername, newPassword);
       
    }

    /**
     * Test of returnLoginStatus method, of class Login.
     */
    @org.junit.jupiter.api.Test
    public void testReturnLoginStatus() {
        System.out.println("returnLoginStatus");
        String username = "pal_1";
        String password = "gemia.89K";
        String newPassword = "";
        String newUsername = "";
        Login instance = new Login();
        String expResult = "";
        String result = instance.returnLoginStatus(username, password, newPassword, newUsername);
       
    }
}
