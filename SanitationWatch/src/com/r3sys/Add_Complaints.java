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
 * Servlet implementation class Add_Complaints
 */
public class Add_Complaints extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Add_Complaints() {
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
        String cstatement = request.getParameter("statement");
        String date = request.getParameter("date");

        try (Connection con = Dbconnection.connect();
             PreparedStatement pstmt = con.prepareStatement("INSERT INTO complaints VALUES (?, ?, ?, ?, ?, ?)")) {

            int cid = GetSet3.getCid();
            int uid = GetSet.getUid();
            int mid = GetSet1.getMid();
            int tid = GetSet2.getTid();

            pstmt.setInt(1, cid);
            pstmt.setInt(2, uid);
            pstmt.setInt(3, mid);
            pstmt.setInt(4, tid);
            pstmt.setString(5, cstatement);
            pstmt.setString(6, date);

            int i = pstmt.executeUpdate();
            if (i > 0) {
                response.sendRedirect("Add_Complaints.html");
            } else {
            	response.sendRedirect("error.html");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().write("An error occurred while adding the complaint.");
        }
    }
}