/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fu.swt301.sms.servlet;

/**
 *
 * @author Lenovo
 */

import jakarta.servlet.http.*;

import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class LogoutServletIT {

    @Test
    void logout() throws Exception {

        LogoutServlet servlet = new LogoutServlet();

        HttpServletRequest request = mock(HttpServletRequest.class);

        HttpServletResponse response = mock(HttpServletResponse.class);

        HttpSession session = mock(HttpSession.class);

        when(request.getSession(false))
                .thenReturn(session);

        servlet.doGet(request, response);

        verify(session).invalidate();

        verify(response).sendRedirect("login");

    }

}
