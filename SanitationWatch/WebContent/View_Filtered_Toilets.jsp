<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<%@ page import="com.r3sys.Dbconnection" %>
<%@ page import="java.text.DecimalFormat" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Nearby Toilets</title>
  <style>
    @import url('https://fonts.googleapis.com/css2?family=Poppins:wght@400;600&display=swap');
    * { margin: 0; padding: 0; box-sizing: border-box; }
    body {
      font-family: 'Poppins', sans-serif;
      background: #fffefc;
      padding: 40px;
      color: #333;
    }
    .container {
      max-width: 1000px;
      margin: auto;
      background: #ffffff;
      padding: 30px;
      border-radius: 12px;
      box-shadow: 0 6px 20px rgba(0, 0, 0, 0.1);
    }
    h1 {
      text-align: center;
      color: #5c3d2e;
      margin-bottom: 10px;
      font-size: 28px;
    }
    p.location-text {
      text-align: center;
      margin-bottom: 20px;
      font-size: 16px;
      color: #555;
    }
    table {
      width: 100%;
      border-collapse: collapse;
      margin-top: 10px;
    }
    table th, table td {
      border: 1px solid #ddd;
      padding: 12px;
      text-align: center;
      font-size: 15px;
    }
    th {
      background-color: #5c3d2e;
      color: #fff;
      font-weight: 600;
    }
    tr:nth-child(even) { background-color: #f9f9f9; }
    @media (max-width: 768px) {
      table, thead, tbody, th, td, tr {
        display: block;
      }
      tr { margin-bottom: 15px; }
      td {
        text-align: right;
        padding-left: 50%;
        position: relative;
      }
      td::before {
        content: attr(data-label);
        position: absolute;
        left: 15px;
        width: 45%;
        text-align: left;
        font-weight: bold;
        color: #555;
      }
    }
  </style>
</head>
<body>
  <div class="container">
    <h1>Nearby Toilets</h1>

<%
  String latParam = request.getParameter("lat");
  String lonParam = request.getParameter("lon");
  double userLat = 0.0, userLon = 0.0;
  boolean validInput = true;

  if (latParam == null || lonParam == null || latParam.trim().isEmpty() || lonParam.trim().isEmpty()) {
      validInput = false;
  } else {
      try {
          userLat = Double.parseDouble(latParam);
          userLon = Double.parseDouble(lonParam);
      } catch (Exception e) {
          validInput = false;
      }
  }

  if (!validInput) {
%>
    <p class="location-text" style="color:red;">Invalid coordinates provided.</p>
<%
  } else {
      double radius = 2.0; // km
      Connection con = Dbconnection.connect();
      if (con != null) {
          String sql = "SELECT *, " +
              "(6371 * ACOS(COS(RADIANS(?)) * COS(RADIANS(latitude)) * " +
              "COS(RADIANS(longitude) - RADIANS(?)) + SIN(RADIANS(?)) * SIN(RADIANS(latitude)))) AS distance " +
              "FROM toilet WHERE tstatus = 'Active' HAVING distance <= ? ORDER BY distance ASC";

          PreparedStatement pstmt = null;
          ResultSet rs = null;
          try {
              pstmt = con.prepareStatement(sql);
              pstmt.setDouble(1, userLat);
              pstmt.setDouble(2, userLon);
              pstmt.setDouble(3, userLat);
              pstmt.setDouble(4, radius);

              rs = pstmt.executeQuery();
              boolean hasResults = false;
%>
    <p class="location-text">Showing toilets near: <strong><%= userLat %>, <%= userLon %></strong></p>
    <table>
      <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Location</th>
        <th>Latitude</th>
        <th>Longitude</th>
        <th>Distance (km)</th>
      </tr>
<%
              DecimalFormat df = new DecimalFormat("#.##");
              while (rs.next()) {
                  hasResults = true;
%>
      <tr>
        <td><%= rs.getInt("tid") %></td>
        <td><%= rs.getString("ttype") %></td> <!-- Changed from tname -->
        <td><%= rs.getString("tlocation") %></td>
        <td><%= rs.getDouble("latitude") %></td>
        <td><%= rs.getDouble("longitude") %></td>
        <td><%= df.format(rs.getDouble("distance")) %></td>
      </tr>
<%
              }

              if (!hasResults) {
%>
      <tr>
        <td colspan="6" style="color:#d9534f;">No nearby toilets found within <%= radius %> km.</td>
      </tr>
<%
              }
          } catch (Exception e) {
%>
      <tr>
        <td colspan="6" style="color:red;">Error occurred while fetching data: <%= e.getMessage() %></td>
      </tr>
<%
              e.printStackTrace();
          } finally {
              try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
              try { if (pstmt != null) pstmt.close(); } catch (SQLException ignored) {}
              try { con.close(); } catch (SQLException ignored) {}
          }
      } else {
%>
    <p style="color:red;">Database connection failed.</p>
<%
      }
  }
%>
    </table>
  </div>
</body>
</html>
