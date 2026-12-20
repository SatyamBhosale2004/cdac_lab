<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<div class=container>
		<%
			int fnum = Integer.parseInt(request.getParameter("firstNum"));
			int snum = Integer.parseInt(request.getParameter("secondNum"));
		
		%>
		
		<h1 style ="color:green; text-align:center">Sum of <%= fnum %> and <%= snum %> is <%= (fnum + snum) %></h1>
	</div>
	
</body>
</html>