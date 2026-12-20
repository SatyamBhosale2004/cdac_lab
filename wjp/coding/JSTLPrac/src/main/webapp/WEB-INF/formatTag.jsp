<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<c:set var="amount" value="2157.34" />

	<fmt:parseNumber integerOnly="true" value="${amount}" type="number"
		var="a" />
	<p>Formatted amount is ${a}</p>

	<p>
		Today's date is
		<%=new java.util.Date()%>
	</p>


	<c:set var="mydate" value="<%=new java.util.Date()%>" />
	<fmt:formatDate value="${mydate}" type="both" timeStyle="short"
		dateStyle="long" var="d" />
	<p>Formatted Date Is ${d}</p>


	<c:set var="cdate" value="08-01-2017" />
	<fmt:parseDate value="${cdate}" var="customDate" pattern="dd-mm-yyyy" />
	<p>Custom date is ${customDate}</p>

	<jsp:useBean id="now" class="java.util.Date" />
	<fmt:formatDate var="year" value="${now}" pattern="yyyy" />
	<p>Current year: ${year}</p>
	<p>Previous year: ${year - 1}</p>
</body>
</html>