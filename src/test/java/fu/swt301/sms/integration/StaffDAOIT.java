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
import fu.swt301.sms.entity.Role;
import fu.swt301.sms.entity.Staff;
import java.math.BigDecimal;
import java.sql.Date;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StaffDAOIT {

    private StaffDAO dao;

    @BeforeEach
    void setUp() {

        dao = new StaffDAO();

    }
    
    
    //reset dữ liệu để tránh bị trùng
    private Staff createTestStaff(String code, String email, String phone) {

    Role role = new Role();
    role.setRoleID(2); // USER

    Staff staff = new Staff();

    staff.setStaffCode(code);
    staff.setFullName("JUnit Test");
    staff.setDateOfBirth(Date.valueOf("2000-01-01"));
    staff.setGender(true);
    staff.setPhoneNumber(phone);
    staff.setEmail(email);
    staff.setPassword("123456");
    staff.setDepartment("IT");
    staff.setPosition("Developer");
    staff.setSalary(new BigDecimal("10000000"));
    staff.setHireDate(Date.valueOf("2025-01-01"));
    staff.setRole(role);
    staff.setIsActive(true);

    return staff;
}

    
    
    @Test
        //JUnit > StaffDAO>SQL Server>ResultSet>Staff
void testGetStaffById() {

    Staff staff = dao.getStaffById(1);

    assertNotNull(staff);

    assertEquals(1, staff.getStaffID());

    assertNotNull(staff.getRole());

}


@Test
void testGetStaffByIdNotFound() {

    Staff staff = dao.getStaffById(99999);

    assertNull(staff);

}



@Test
void testGetByEmail() {

    Staff staff = dao.getByEmail("admin@gmail.com");

    assertNotNull(staff);

    assertEquals("admin@gmail.com",
            staff.getEmail());

}



@Test
void testGetByEmailNotFound() {

    Staff staff = dao.getByEmail("abcxyz@gmail.com");

    assertNull(staff);

}



@Test
void testGetAllStaff() {

    List<Staff> list = dao.getAllStaff();

    assertNotNull(list);

    assertFalse(list.isEmpty());

}



@Test
void testGetTotalStaff() {

    int total = dao.getTotalStaff(
            null,
            null,
            null,
            null);

    assertTrue(total > 0);

}



@Test
void testCreateStaff() {

    String code = "IT" + System.currentTimeMillis();
    String email = code + "@gmail.com";
    String phone = "09" + System.currentTimeMillis() % 100000000;

    Staff staff = createTestStaff(code, email, phone);

    dao.createStaff(staff);

    Staff created = dao.getByEmail(email);

    assertNotNull(created);

    assertEquals(code, created.getStaffCode());

    assertEquals(email, created.getEmail());

    // Cleanup
    dao.deleteStaff(created.getStaffID());

}



@Test
void testUpdateStaff() {

    String code = "UP" + System.currentTimeMillis();
    String email = code + "@gmail.com";
    String phone = "08" + System.currentTimeMillis() % 100000000;

    Staff staff = createTestStaff(code, email, phone);

    dao.createStaff(staff);

    Staff created = dao.getByEmail(email);

    assertNotNull(created);

    created.setFullName("Updated Staff");

    dao.updateStaff(created);

    Staff updated = dao.getStaffById(created.getStaffID());

    assertEquals("Updated Staff", updated.getFullName());

    dao.deleteStaff(created.getStaffID());

}



@Test
void testDeleteStaff() {

    String code = "DL" + System.currentTimeMillis();
    String email = code + "@gmail.com";
    String phone = "07" + System.currentTimeMillis() % 100000000;

    Staff staff = createTestStaff(code, email, phone);

    dao.createStaff(staff);

    Staff created = dao.getByEmail(email);

    assertNotNull(created);

    int id = created.getStaffID();

    dao.deleteStaff(id);

    Staff deleted = dao.getStaffById(id);

    assertNull(deleted);

}



@Test
void testFilterDepartment() {

    List<Staff> list = dao.getStaffByFilter(
            null,
            null,
            "IT",
            null);

    assertNotNull(list);

    assertFalse(list.isEmpty());

}



@Test
void testPaging() {

    List<Staff> list = dao.getStaffByPage(
            null,
            null,
            null,
            null,
            1,
            5);

    assertNotNull(list);

    assertTrue(list.size() <= 5);

}





}