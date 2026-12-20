<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" isELIgnored="false" import="java.util.ArrayList"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>
		<c:out value="${'We are learning jhsp today'}"></c:out>
	</h1>
	<br>
	<c:set var="salary" scope="session" value="${3000*30}" />

	<p>
		Value pf session lvl var sal is
		<c:out value="${salary}" />
	</p>

	<c:if test="${salary > 40000}">
		<p>You are eligible for income tax</p>
	</c:if>

	<c:remove var="salary" scope="session" />

	<p>
		Now value of session level var salary is
		<c:out value="${salary}" />
	</p>

	<c:set var="num" value="24" />

	<c:choose>
		<c:when test="${num%2=0}">
			<c:out value="${num} is even number" />
		</c:when>
		<c:otherwise>
			<c:out value="${num} is odd num" />
		</c:otherwise>
	</c:choose>
	<br>
	<%
	ArrayList<String> list = new ArrayList<>();
	list.add("ciaz");
	list.add("lancer");
	list.add("city");
	list.add("accord");
	pageContext.setAttribute("mylist", list);
	%>

	<c:forEach items="${pageScope.mylist}" var="item"
		varStatus="loopCounter">
		<c:out value="${item}" />
		<br>
	</c:forEach>

	<jsp:scriplet>
		String name = "Satyam-Ankit-Mitesh";
		pageContext.setAttribute("namelist",names);
	</jsp:scriplet>
	<br>
	<c:forTokens delims="-" items="${pageScope.namelist}" var="fname">
		<c:out value="${fname}" /> &nbsp;
	</c:forTokens>

</body>
</html>