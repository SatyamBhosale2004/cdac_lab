<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
	int amount = Integer.parseInt(request.getParameter("amount"));
	int ans = amount / 80;
	%>>
	<h1>
		Your amount is
		<%=ans%>>
	</h1>
	>
</body>
</html>