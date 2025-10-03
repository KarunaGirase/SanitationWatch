<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="com.r3sys.*" %>
<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>View Complaints</title>
<style>
  @import url('https://fonts.googleapis.com/css2?family=Poppins:wght@400;600&display=swap');

  body {
    font-family: 'Poppins', sans-serif;
    background-color: #fefaf6;
    margin: 0;
    padding: 30px;
  }

  h1 {
    text-align: center;
    color: #5c3d2e;
    margin-bottom: 30px;
  }

  table {
    width: 90%;
    margin: 0 auto;
    border-collapse: collapse;
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
    background-color: #ffffff;
    border-radius: 10px;
    overflow: hidden;
  }

  th, td {
    padding: 12px 16px;
    text-align: center;
    border-bottom: 1px solid #ddd;
  }

  th {
    background-color: #5c3d2e;
    color: white;
    font-weight: 600;
  }

  tr:hover {
    background-color: #f2f2f2;
  }
</style>
</head>
<body>

<h1>View Complaints</h1>

<%
  int cid = GetSet3.getCid();
  int mid = GetSet1.getMid();
  int uid = GetSet.getUid();
  int tid = GetSet2.getTid();
  System.out.println("Get Mid Sucess"+mid);

  Connection con = Dbconnection.connect();
  PreparedStatement pstmt = con.prepareStatement("SELECT * FROM complaints WHERE mid = ?");
  pstmt.setInt(1, mid);
  ResultSet rs = pstmt.executeQuery();
%>

<table>
  <tr>
    <th>Complaint ID</th>
    <th>Municipality ID</th>
    <th>User ID</th>
    <th>Toilet ID</th>
    <th>Complaint Statement</th>
    <th>Date</th>
  </tr>
<%
  while(rs.next()) {
%>
  <tr>
    <td><%= rs.getInt(1) %></td>
    <td><%= rs.getInt(2) %></td>
    <td><%= rs.getInt(3) %></td>
    <td><%= rs.getInt(4) %></td>
    <td><%= rs.getString(5) %></td>
    <td><%= rs.getString(6) %></td>
  </tr>
<%
  }
%>
</table>

</body>
</html>
