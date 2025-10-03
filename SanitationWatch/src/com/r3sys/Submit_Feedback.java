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
 * Servlet implementation class Submit_Feedback
 */
public class Submit_Feedback extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Submit_Feedback() {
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
		String rating = request.getParameter("ratings");
		String comments = request.getParameter("comments");
		String date = request.getParameter("date");

		int uid = GetSet.getUid();
		int tid = GetSet2.getTid();
		int mid = GetSet1.getMid();


		System.out.println("Received Feedback:");
		System.out.println("Rating: " + rating);
		System.out.println("Comments: " + comments);
		System.out.println("Date: " + date);
		System.out.println("UID: " + uid + ", TID: " + tid + ", MID: " + mid);

		try (Connection con = Dbconnection.connect()) {
			String sql = "INSERT INTO feedback (uid, tid, rating, comments, date, mid) VALUES (?, ?, ?, ?, ?, ?)";
			PreparedStatement pstmt = con.prepareStatement(sql);

			pstmt.setInt(1, uid);
			pstmt.setInt(2, tid);
			pstmt.setString(3, rating);
			pstmt.setString(4, comments);
			pstmt.setString(5, date);
			pstmt.setInt(6, mid);

			int rowsInserted = pstmt.executeUpdate();

			if (rowsInserted > 0) {
				System.out.println("Feedback inserted successfully.");
				response.sendRedirect("Submit_Feedback.html");
			} else {
				System.out.println("Feedback insert failed.");
				response.sendRedirect("error.html");
			}
		} catch (SQLException e) {
			e.printStackTrace();
			response.sendRedirect("error.html");
		}
	}
}