<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<c:set var="mymessage" value="Hi Hello u There? Hows U" scope="page" />

	<p>
		My Message Is ${mymessage}

		<c:if test="${fn:contains(mymessage,'Hi')}">
			<p>Hi found in my message</p>
		</c:if>

		<c:if test="${fn:endsWith(mymessage,'U')}">
			<p>my message ends With U</p>
		</c:if>
	<p>Index of U in my message is : ${fn:indexOf(mymessage,'U')}</p>

	<c:set var="mymessage2" value="${fn:toLowerCase(mymessage)}"
		scope="page" />
	<p>
		<c:out value="${mymessage2}" />
	</p>

	<p>Let's Say ${fn:substring(mymessage,3,8)}</p>

	<p>Length of my message is ${fn:length(mymessage)}</p>

	<p>${fn:replace(mymessage,'U','u')}</p>
</body>
</html>