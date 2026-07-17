/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fu.swt301.sms.filter;

/**
 *
 * @author Lenovo
 */

import fu.swt301.sms.entity.Role;
import fu.swt301.sms.entity.Staff;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;



public class AuthFilterIT {
    private AuthFilter filter;

    private HttpServletRequest request;
    private HttpServletResponse response;
    private HttpSession session;
    private FilterChain chain;

    @BeforeEach
    void setUp() {

        filter = new AuthFilter();

        request = mock(HttpServletRequest.class);
        response = mock(HttpServletResponse.class);
        session = mock(HttpSession.class);
        chain = mock(FilterChain.class);
    }

    @Test
    void testPublicLoginPage()
            throws IOException, ServletException {

        when(request.getRequestURI()).thenReturn("/login");

        filter.doFilter(request, response, chain);

        verify(chain).doFilter(request, response);

        verify(response, never()).sendRedirect(anyString());
    }

    @Test 
//user=null
    void testNoSession()
            throws IOException, ServletException {

        when(request.getRequestURI()).thenReturn("/staff-list");
        when(request.getSession(false)).thenReturn(null);

        filter.doFilter(request, response, chain);

        verify(response).sendRedirect("login");

        verify(chain, never()).doFilter(any(), any());
    }

    @Test
            //USER truy cập CRUD
    void testSessionButNoUser()
            throws IOException, ServletException {

        when(request.getRequestURI()).thenReturn("/staff-list");

        when(request.getSession(false)).thenReturn(session);

        when(session.getAttribute("user")).thenReturn(null);

        filter.doFilter(request, response, chain);

        verify(response).sendRedirect("login");

        verify(chain, never()).doFilter(any(), any());
    }

    @Test
            //usẻ ko thể truy cập CRUD
    void testUserCannotAccessCrud()
            throws IOException, ServletException {

        Role role = new Role();
        role.setRoleID(2);

        Staff user = new Staff();
        user.setRole(role);

        when(request.getRequestURI()).thenReturn("/staff-crud");

        when(request.getSession(false)).thenReturn(session);

        when(session.getAttribute("user")).thenReturn(user);

        filter.doFilter(request, response, chain);

        verify(response).sendRedirect("staff-list");

        verify(chain, never()).doFilter(any(), any());
    }

    @Test
            //ADMIN truy cập CRUD
    void testAdminCanAccessCrud()
            throws IOException, ServletException {

        Role role = new Role();
        role.setRoleID(1);

        Staff user = new Staff();
        user.setRole(role);

        when(request.getRequestURI()).thenReturn("/staff-crud");

        when(request.getSession(false)).thenReturn(session);

        when(session.getAttribute("user")).thenReturn(user);

        filter.doFilter(request, response, chain);

        verify(chain).doFilter(request, response);

        verify(response, never()).sendRedirect(anyString());
    }
}
