<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ page import="com.r3sys.*" %>
<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="ISO-8859-1">
  <title>View My Feedback</title>
  <style>
    body {
      font-family: 'Poppins', sans-serif;
      background-color: #fffaf3;
      padding: 40px;
    }

    h1 {
      color: #5c3d2e;
      text-align: center;
      margin-bottom: 30px;
    }

    table {
      width: 100%;
      border-collapse: collapse;
      background: #fdf3eb;
      box-shadow: 0 4px 10px rgba(0,0,0,0.1);
      border-radius: 10px;
      overflow: hidden;
    }

    th, td {
      padding: 14px;
      text-align: left;
      border-bottom: 1px solid #ddd;
    }

    th {
      background-color: #a55c52;
      color: #fff;
    }

    tr:hover {
      background-color: #f5e6de;
    }
  </style>
</head>
<body>

<h1>My Feedback</h1>
<%
int uid = GetSet.getUid();
int tid = GetSet2.getTid();
int mid = GetSet1.getMid();
Connection con = Dbconnection.connect();
PreparedStatement pstmt = con.prepareStatement("select * from feedback where uid =?");
pstmt.setInt(1, uid);
ResultSet rs = pstmt.executeQuery();
%>

<table>
  <tr>
    <th>ID</th>
    <th>User ID</th>
    <th>Toilet ID</th>
    <th>Rating</th>
    <th>Comment</th>
    <th>Date</th>
    <th>Municipality ID</th>
  </tr>
<%
while(rs.next()) {
%>
  <tr>
    <td><%= rs.getInt(1) %></td>
    <td><%= rs.getInt(2) %></td>
    <td><%= rs.getInt(3) %></td>
    <td><%= rs.getString(4) %></td>
    <td><%= rs.getString(5) %></td>
    <td><%= rs.getString(6) %></td>
    <td><%= rs.getInt(7) %></td>
  </tr>
<%
}
%>
</table>

</body>
</html>
