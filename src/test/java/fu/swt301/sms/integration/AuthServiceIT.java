/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fu.swt301.sms.integration;

/**
 *
 * @author Lenovo
 */


import fu.swt301.sms.dao.StaffDAO;
import fu.swt301.sms.entity.Staff;
import fu.swt301.sms.service.AuthService;
import org.junit.jupiter.api.AfterEach;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


class AuthServiceIT {

    private AuthService authService;

    
    @BeforeEach
void setUp() {

    authService = new AuthService();

    authService.restoreLoginState(1);

}
    
    
    @Test
void testLoginSuccess() {

    Staff staff =
            authService.login(
                    "admin@gmail.com",
                    "admin123");

    assertNotNull(staff);

    assertEquals(
            "admin@gmail.com",
            staff.getEmail());

}



@Test
void testLoginWrongEmail() {

    Staff staff =
            authService.login(
                    "abc@gmail.com",
                    "admin123");

    assertNull(staff);

}



@Test
void testLoginWrongPassword() {

    Staff staff =
            authService.login(
                    "admin@gmail.com",
                    "abcdef");

    assertNull(staff);

}






@Test
void testIncreaseFailedAttempts() {

    authService.login(
            "admin@gmail.com",
            "wrong");

    StaffDAO dao = new StaffDAO();

    Staff staff = dao.getByEmail("admin@gmail.com");

    assertEquals(1, staff.getFailedAttempts());

}




@Test
void testLockAccount() {

    for (int i = 0; i < 5; i++) {

        authService.login(
                "admin@gmail.com",
                "wrong");

    }

    StaffDAO dao = new StaffDAO();

    Staff admin =
            dao.getByEmail("admin@gmail.com");

    assertEquals(5,
            admin.getFailedAttempts());

    assertNotNull(
            admin.getLockTime());

    Staff login =
            authService.login(
                    "admin@gmail.com",
                    "admin123");

    assertNull(login);

}




@Test
void testRestoreLoginState() {

    authService.restoreLoginState(1);

    Staff staff =
            authService.login(
                    "admin@gmail.com",
                    "admin123");

    assertNotNull(staff);

}





@AfterEach
void tearDown() {

    authService.restoreLoginState(1);

}
}