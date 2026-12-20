<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%--import JSTL supplied core tag library --%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h4>Welcome 2 Spring MVC !!!!</h4>
	<%-- request GET /ctx_path/test/test1--%>
	<c:url var="url" value="/test/test1" />
	<h5>
		<a href="${url}">Test Model And View</a>
	</h5>
	<%-- request GET /ctx_path/test/test2--%>
	<c:url var="url" value="/test/test2" />
	<h5>
		<a href="${url}">Test Model Map</a>
	</h5>
	<%-- request GET /ctx_path/users/list--%>
	<c:url var="url" value="/users/list" />
	<h5>
		<a href="${url}">User List</a>
	</h5>

</body>
