package com.r3sys;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class User_Registration
 */
public class User_Registration extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public User_Registration() {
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
		int uid=0;
		String uname = request.getParameter("name");
		String ucontact = request.getParameter("contact");
		String uemail = request.getParameter("email");
		String upassword = request.getParameter("password");
		
		try {
			Connection con = Dbconnection.connect();
			PreparedStatement pstmt = con.prepareStatement("insert into user values(?,?,?,?,?)");
			pstmt.setInt(1, uid);
			pstmt.setString(2,uname);
			pstmt.setString(3,ucontact);
			pstmt.setString(4,uemail);
			pstmt.setString(5, upassword);
			int i = pstmt.executeUpdate();
			if(i>0){
				response.sendRedirect("User_Login.html");
			}
			else{
				response.sendRedirect("error.html");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
