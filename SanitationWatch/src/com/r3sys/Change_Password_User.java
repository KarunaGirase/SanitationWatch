package com.r3sys;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Change_Password_User
 */
public class Change_Password_User extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Change_Password_User() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String uemail = request.getParameter("email");
        String upassword = request.getParameter("password_old");
        String newPass = request.getParameter("password_new");

        try (Connection con = Dbconnection.connect()) {
            // Check old password
            PreparedStatement check = con.prepareStatement("select * from user where uemail = ? and upassword = ?");
            check.setString(1, uemail);
            check.setString(2, upassword);
            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                // Old password matched – update new password
                PreparedStatement update = con.prepareStatement("update user set upassword = ? where uemail = ?");
                update.setString(1, newPass);
                update.setString(2, uemail);
                int i = update.executeUpdate();

                if (i > 0) {
                	
                	 response.sendRedirect("Change_Password.html");
                } else {
                	 response.sendRedirect("error.html");
                    
                }
            
            }
        } catch (Exception e) {
            e.printStackTrace();
            
        }
      
	}


		
	}


