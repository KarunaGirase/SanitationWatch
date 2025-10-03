<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="com.r3sys.*" %>
<%@ page import="java.sql.*" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<%
int tid = Integer.parseInt(request.getParameter("id"));
Connection con = Dbconnection.connect();

PreparedStatement pstmt = con.prepareStatement("DELETE FROM toilet WHERE tid = ?");
pstmt.setInt(1,tid);
int i = pstmt.executeUpdate();
if (i>0){
	response.sendRedirect("View_Toilets.jsp");
}
%>
</body>
</html>