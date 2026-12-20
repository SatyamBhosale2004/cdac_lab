<%@ page language="java" contentType="text/html; charset=UTF-8" errorPage="issues.jsp"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<% int fnum = Integer.parseInt(request.getParameter("fnum")); 
		int snum = Integer.parseInt(request.getParameter("snum"));
	%>
	
	<h1 style = "color:green; text-align: center;">Division of <%= fnum %> and <%= snum %> is <%= (fnum/snum) %></h1>
</body>
</html>