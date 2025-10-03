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
 * Servlet implementation class Municipality_Login
 */
public class Municipality_Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Municipality_Login() {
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

		try {

			Connection con =Dbconnection.connect();
			String memail = request.getParameter("email");
			String mpassword = request.getParameter("password");
			
			PreparedStatement pstmt = con.prepareStatement("select * from municipality where memail = ? and mpassword=?");
			pstmt.setString(1, memail);
			pstmt.setString(2, mpassword);
			ResultSet rs = pstmt.executeQuery();
			while(rs.next()){
				int mid = rs.getInt(1);
				GetSet1.setMid(mid);
				System.out.println("mid set sucess="+mid);
				response.sendRedirect("Municipality_Dashboard.html");
			}
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	

}
