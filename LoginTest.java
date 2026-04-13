/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package loginsystem;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class LoginTest {

    private Login user;

    @Before
    public void setUp() {
        user = new Login("kyl_1", "Ch&sec@ke99!", "+27838968976", "Kyle", "Smith");
    }


    @Test
    public void testValidUsername() {
        assertTrue(user.checkUserName());
    }

    @Test
    public void testInvalidUsername() {
        Login user2 = new Login("abc", "Ch&sec@ke99!", "+27838968976", "Kyle", "Smith");
        assertFalse(user2.checkUserName());

        Login user3 = new Login("abcdef", "Ch&sec@ke99!", "+27838968976", "Kyle", "Smith");
        assertFalse(user3.checkUserName());
    }

    @Test
    public void testValidPassword() {
        assertTrue(user.checkPasswordComplexity());
    }

    @Test
    public void testInvalidPassword() {
        Login user2 = new Login("kyl_1", "abcdef", "+27838968976", "Kyle", "Smith");
        assertFalse(user2.checkPasswordComplexity());

        Login user3 = new Login("kyl_1", "ABCDEFGH", "+27838968976", "Kyle", "Smith");
        assertFalse(user3.checkPasswordComplexity());

        Login user4 = new Login("kyl_1", "Abcdefgh", "+27838968976", "Kyle", "Smith");
        assertFalse(user4.checkPasswordComplexity());
    }

    @Test
    public void testValidPhone() {
        assertTrue(user.checkCellPhoneNumber());
    }

    @Test
    public void testInvalidPhone() {
        Login user2 = new Login("kyl_1", "Ch&sec@ke99!", "123456789", "Kyle", "Smith");
        assertFalse(user2.checkCellPhoneNumber());

        Login user3 = new Login("kyl_1", "Ch&sec@ke99!", "+1234567890", "Kyle", "Smith");
        assertFalse(user3.checkCellPhoneNumber());
    }
    @Test
    public void testLoginSuccess() {
        assertTrue(user.loginUser("kyl_1", "Ch&sec@ke99!"));
    }

    @Test
    public void testLoginFail() {
        assertFalse(user.loginUser("kyl_1", "wrong"));
    }
}