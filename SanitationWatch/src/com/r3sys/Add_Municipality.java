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
 * Servlet implementation class Add_Municipality
 */
public class Add_Municipality extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Add_Municipality() {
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
		int mid =0;
		String mname = request.getParameter("name");
		String mzone = request.getParameter("zone");
		String mcontact = request.getParameter("contact");
		String memail = request.getParameter("email");
		String mpassword = request.getParameter("password");
		
		
		Connection con = Dbconnection.connect();
		try {
			PreparedStatement pstmt = con.prepareStatement("insert into municipality values(?,?,?,?,?,?)");
			pstmt.setInt(1, mid);
			pstmt.setString(2, mname);
			pstmt.setString(3, mzone);
			pstmt.setString(4, mcontact);
			pstmt.setString(5, memail);
			pstmt.setString(6, mpassword);
			
			
			int i = pstmt.executeUpdate();
			if(i>0){
				response.sendRedirect("Add_Municipality.html");
				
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
