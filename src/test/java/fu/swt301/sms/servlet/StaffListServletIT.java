/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fu.swt301.sms.servlet;

/**
 *
 * @author Lenovo
 */
import fu.swt301.sms.entity.Staff;
import fu.swt301.sms.service.StaffService;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;


public class StaffListServletIT {
    private StaffListServlet servlet;

    private StaffService staffService;

    private HttpServletRequest request;

    private HttpServletResponse response;

    private RequestDispatcher dispatcher;

    @BeforeEach
    void setUp() throws Exception {

        servlet = new StaffListServlet();

        staffService = mock(StaffService.class);

        request = mock(HttpServletRequest.class);

        response = mock(HttpServletResponse.class);

        dispatcher = mock(RequestDispatcher.class);

        Field field = StaffListServlet.class.getDeclaredField("staffService");

        field.setAccessible(true);

        field.set(servlet, staffService);

        when(request.getRequestDispatcher("staff-list.jsp"))
                .thenReturn(dispatcher);
    }

    @Test
    void testLoadFirstPage()
            throws ServletException, IOException {

        List<Staff> list = Arrays.asList(
                new Staff(),
                new Staff());

        when(request.getParameter("searchCode")).thenReturn(null);
        when(request.getParameter("searchName")).thenReturn(null);
        when(request.getParameter("searchDepartment")).thenReturn(null);
        when(request.getParameter("searchStatus")).thenReturn(null);
        when(request.getParameter("page")).thenReturn("1");

        when(staffService.getStaffByPage(
                any(),
                any(),
                any(),
                any(),
                eq(1),
                eq(5)))
                .thenReturn(list);

        when(staffService.getTotalStaff(
                any(),
                any(),
                any(),
                any()))
                .thenReturn(10);

        servlet.doGet(request, response);

        verify(request).setAttribute("currentPage", 1);

        verify(request).setAttribute("totalPage", 2);

        verify(request).setAttribute("staffList", list);

        verify(dispatcher).forward(request, response);
    }

    @Test
    void testInvalidPageShouldDefaultToOne()
            throws ServletException, IOException {

        when(request.getParameter("page"))
                .thenReturn("abc");

        when(staffService.getStaffByPage(
                any(),
                any(),
                any(),
                any(),
                eq(1),
                eq(5)))
                .thenReturn(Collections.emptyList());

        when(staffService.getTotalStaff(
                any(),
                any(),
                any(),
                any()))
                .thenReturn(0);

        servlet.doGet(request, response);

        verify(request).setAttribute("currentPage", 1);

        verify(request).setAttribute("totalPage", 0);

        verify(dispatcher).forward(request, response);
    }

    @Test
    void testSearchByDepartment()
            throws ServletException, IOException {

        when(request.getParameter("searchDepartment"))
                .thenReturn("IT");

        when(request.getParameter("page"))
                .thenReturn("2");

        when(staffService.getStaffByPage(
                any(),
                any(),
                eq("IT"),
                any(),
                eq(2),
                eq(5)))
                .thenReturn(Collections.singletonList(new Staff()));

        when(staffService.getTotalStaff(
                any(),
                any(),
                eq("IT"),
                any()))
                .thenReturn(6);

        servlet.doGet(request, response);

        verify(request).setAttribute("currentPage", 2);

        verify(request).setAttribute("totalPage", 2);

        verify(dispatcher).forward(request, response);
    }
}
