package com.r3sys;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Change_Password_Municipality
 */
public class Change_Password_Municipality extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Change_Password_Municipality() {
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
		doGet(request, response);
		String memail = request.getParameter("email");
        String mpassword = request.getParameter("password_old");
        String newPass = request.getParameter("password_new");

        try (Connection con = Dbconnection.connect()) {
            // Check old password
            PreparedStatement check = con.prepareStatement("select * from municipality where memail = ? and mpassword = ?");
            check.setString(1, memail);
            check.setString(2, mpassword);
            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                // Old password matched – update new password
                PreparedStatement update = con.prepareStatement("update municipality set mpassword = ? where memail = ?");
                update.setString(1, newPass);
                update.setString(2, memail);
                int i = update.executeUpdate();

                if (i > 0) {
                	
                	 response.sendRedirect("Change_Password_Municipality.html");
                } else {
                	 response.sendRedirect("error.html");
                    
                }
            
            }
        } catch (Exception e) {
            e.printStackTrace();
            
        }
      
	}


	

}
