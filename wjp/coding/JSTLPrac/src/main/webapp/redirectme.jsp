<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<c:if test="${param.radChoice==0}">
		<c:redirect url="https://www.google.com" />
	</c:if>

	<c:if test="${param.radChoice==1}">
		<c:redirect url="https://www.yahoo.com" />
	</c:if>
</body>
</html>