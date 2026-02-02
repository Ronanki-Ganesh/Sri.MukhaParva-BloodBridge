
package com.srimukhaparva;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String bloodGroup = request.getParameter("bloodGroup");

        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            String sql = "INSERT INTO users (name, email, password, blood_group) VALUES (?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, bloodGroup);
            int result = ps.executeUpdate();
            if (result > 0) {
                response.getWriter().println("Registration successful for " + name);
            } else {
                response.getWriter().println("Registration failed.");
            }
        } catch (SQLException e) {
            response.getWriter().println("Error: " + e.getMessage());
        } finally {
            DBUtil.close(conn, ps);
        }
    }
}
