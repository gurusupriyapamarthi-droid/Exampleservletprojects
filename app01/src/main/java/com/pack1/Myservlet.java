package com.pack1;

import java.io.IOException;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/hello")
public class Myservlet implements Servlet {

    
    public Myservlet() {
        System.out.println("no arg constructor called");
    }

	
	public void init(ServletConfig config) throws ServletException {
		System.out.println("init method called");
	}


	public void destroy() {
		System.out.println("destroy method called");
	}

	
	public ServletConfig getServletConfig() {
		
		return null;
	}

	
	public String getServletInfo() {
		
		return null; 
	}

	
	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		System.out.println("service method called");
	}

}
