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
 * Servlet implementation class addtoilet
 */
public class addtoilet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public addtoilet() {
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
	
		  String tlocation = request.getParameter("location");
	        String ttype = request.getParameter("type");
	        String tstatus = request.getParameter("status");
	        String latStr = request.getParameter("latitude");
	        String lonStr = request.getParameter("longitude");

	        double latitude = 0.0;
	        double longitude = 0.0;

	        try {
	            latitude = Double.parseDouble(latStr);
	            longitude = Double.parseDouble(lonStr);
	        } catch (NumberFormatException e) {
	            e.printStackTrace();
	            response.sendRedirect("error.html");
	            return;
	        }

	        int mid = GetSet1.getMid();
	        Connection con = Dbconnection.connect();

	        try {
	        	PreparedStatement pstmt = con.prepareStatement(
	        		    "INSERT INTO toilet (tlocation, ttype, tstatus, mid, latitude, longitude) VALUES (?, ?, ?, ?, ?, ?)",
	        		    PreparedStatement.RETURN_GENERATED_KEYS
	        		);

	        		pstmt.setString(1, tlocation); 
	        		pstmt.setString(2, ttype);
	        		pstmt.setString(3, tstatus);
	        		pstmt.setInt(4, mid);
	        		pstmt.setDouble(5, latitude);
	        		pstmt.setDouble(6, longitude);


	            int i = pstmt.executeUpdate();
	            if (i > 0) {
	                ResultSet rs = pstmt.getGeneratedKeys(); 
	                if (rs.next()) {
	                    int tid1 = rs.getInt(1); 
	                    request.getSession().setAttribute("tid", tid1);
	                    GetSet2.setTid(tid1); 
	                    System.out.println("Toilet added with ID: " + tid1); 
	                }

	                response.sendRedirect("Addtoilets.html");
	            } else {
	                response.sendRedirect("error.html");
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	

	

}
