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
import fu.swt301.sms.service.AuthService;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.*;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.mockito.Mockito.*;

public class LoginServletIT {

    @Test
    void loginSuccess() throws Exception {

        LoginServlet servlet = new LoginServlet();

        AuthService authService = mock(AuthService.class);

        Field field = LoginServlet.class.getDeclaredField("authService");
        field.setAccessible(true);
        field.set(servlet, authService);

        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);
        HttpSession session = mock(HttpSession.class);

        when(request.getParameter("email"))
                .thenReturn("admin@gmail.com");

        when(request.getParameter("password"))
                .thenReturn("admin123");

        when(request.getSession())
                .thenReturn(session);

        when(authService.login(anyString(), anyString()))
                .thenReturn(new Staff());

        servlet.doPost(request, response);

        verify(session).setAttribute(eq("user"), any());

        verify(response).sendRedirect("staff-list");
    }

    @Test
    void loginFail() throws Exception {

        LoginServlet servlet = new LoginServlet();

        AuthService authService = mock(AuthService.class);

        Field field = LoginServlet.class.getDeclaredField("authService");
        field.setAccessible(true);
        field.set(servlet, authService);

        HttpServletRequest request = mock(HttpServletRequest.class);

        HttpServletResponse response = mock(HttpServletResponse.class);

        RequestDispatcher dispatcher = mock(RequestDispatcher.class);

        when(request.getParameter("email"))
                .thenReturn("abc");

        when(request.getParameter("password"))
                .thenReturn("123");

        when(authService.login(anyString(), anyString()))
                .thenReturn(null);

        when(request.getRequestDispatcher("login.jsp"))
                .thenReturn(dispatcher);

        servlet.doPost(request, response);

        verify(request).setAttribute(eq("error"), any());

        verify(dispatcher).forward(request, response);

    }

}
