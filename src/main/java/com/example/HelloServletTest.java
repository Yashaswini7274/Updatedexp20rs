package com.example;

import org.junit.jupiter.api.Test;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

import static org.mockito.Mockito.*;

public class HelloServletTest {

    @Test
    public void testDoGet() throws Exception {

        // Create servlet object
        HelloServlet servlet = new HelloServlet();

        // Mock request & response
        HttpServletRequest request = mock(HttpServletRequest.class);
        HttpServletResponse response = mock(HttpServletResponse.class);

        // Mock writer
        PrintWriter writer = mock(PrintWriter.class);
        when(response.getWriter()).thenReturn(writer);

        // Call doGet()
        servlet.doGet(request, response);

        // Verify output was written
        verify(writer).write("Hello, World!");

        // Optional: verify writer closed
        verify(writer).close();
    }
}