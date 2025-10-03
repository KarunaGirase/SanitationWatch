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

public class Locate_Nearby_Toilets extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public Locate_Nearby_Toilets() {
        super();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        double userLat, userLon;
        double radius = 2.0; // in kilometers

        // Parse coordinates safely
        try {
            userLat = Double.parseDouble(request.getParameter("latitude"));
            userLon = Double.parseDouble(request.getParameter("longitude"));
        } catch (NumberFormatException e) {
            System.err.println("Invalid coordinates received.");
            e.printStackTrace();
            response.sendRedirect("error.html");
            return;
        }

        // Connect to DB
        try (Connection con = Dbconnection.connect()) {
            if (con == null) {
                System.err.println("Database connection failed.");
                response.sendRedirect("error.html");
                return;
            }

            String sql = "SELECT tid FROM toilet WHERE " +
                    "(6371 * ACOS(COS(RADIANS(?)) * COS(RADIANS(latitude)) * " +
                    "COS(RADIANS(longitude) - RADIANS(?)) + SIN(RADIANS(?)) * SIN(RADIANS(latitude)))) <= ?";


            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setDouble(1, userLat);
                ps.setDouble(2, userLon);
                ps.setDouble(3, userLat);
                ps.setDouble(4, radius);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        // Found at least one nearby toilet
                        System.out.println("Nearby toilet found. Redirecting to View_Filtered_Toilets.jsp");
                        response.sendRedirect("View_Filtered_Toilets.jsp?lat=" + userLat + "&lon=" + userLon);
                    } else {
                        // No toilets found nearby
                        System.out.println("No nearby toilets found.");
                        response.sendRedirect("error.html");
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("SQL Exception occurred.");
            e.printStackTrace();
            response.sendRedirect("error.html");
        }
    }
}
