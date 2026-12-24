
package com.Servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.dao.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        String checkSql = "SELECT user_id FROM users WHERE username = ?";
        String insertSql = "INSERT INTO users (username, password) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            // Check whether username already exists
            try (PreparedStatement check =
                    con.prepareStatement(checkSql)) {

                check.setString(1, username);

                try (ResultSet rs = check.executeQuery()) {

                    if (rs.next()) {
                        response.sendRedirect(
                            request.getContextPath() +
                            "/register.jsp?error=1"
                        );
                        return;
                    }
                }
            }

            // Insert new customer
            try (PreparedStatement ps =
                    con.prepareStatement(insertSql)) {

                ps.setString(1, username);
                ps.setString(2, password);

                ps.executeUpdate();
            }

            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );

        } catch (Exception e) {
            throw new ServletException("Registration failed", e);
        }
    }
}
