<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ page import="com.r3sys.*" %>
<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="ISO-8859-1">
  <title>View Municipality</title>
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600&display=swap" rel="stylesheet">
  <style>
    body {
      font-family: 'Poppins', sans-serif;
      background: #fff8f0;
      margin: 0;
      padding: 30px;
    }
    h1 {
      text-align: center;
      color: #5c3d2e;
      margin-bottom: 30px;
    }
    table {
      width: 100%;
      border-collapse: collapse;
      background: white;
      box-shadow: 0 6px 15px rgba(0,0,0,0.1);
    }
    th, td {
      padding: 12px 15px;
      text-align: left;
      border-bottom: 1px solid #ddd;
    }
    th {
      background: #5c3d2e;
      color: white;
    }
    tr:hover {
      background: #f7f0e9;
    }
    a {
      color: #d9534f;
      text-decoration: none;
    }
    a:hover {
      text-decoration: underline;
    }
  </style>
</head>
<body>
  <h1>View Municipality</h1>
  <%
    Connection con = Dbconnection.connect();
    PreparedStatement pstmt = con.prepareStatement("select * from municipality");
    ResultSet rs = pstmt.executeQuery();
  %>
  <table>
    <tr>
      <th>ID</th>
      <th>Name</th>
      <th>Zone</th>
      <th>Contact</th>
      <th>Email</th>
      <th>Password</th>
      <th>Action</th>
    </tr>
    <%
      while(rs.next()) {
    %>
    <tr>
      <td><%= rs.getInt(1) %></td>
      <td><%= rs.getString(2) %></td>
      <td><%= rs.getString(3) %></td>
      <td><%= rs.getString(4) %></td>
      <td><%= rs.getString(5) %></td>
      <td><%= rs.getString(6) %></td>
      <td><a href="Delete_Municipality.jsp?id=<%= rs.getInt(1) %>">Delete</a></td>
    </tr>
    <%
      }
    %>
  </table>
</body>
</html>