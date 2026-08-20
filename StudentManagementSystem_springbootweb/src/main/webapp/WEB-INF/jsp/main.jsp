<%@ page language="java" import="com.src.model.Student" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" isELIgnored="false"%>    
  <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<table border="2" bgcolor="yellow">
	<tr>
		<th>student id</th>
		<th>student name</th>
		<th>student mobile no</th>
		<th>student emailid</th>
		<th>student m1 marks</th>
		<th>student m2 marks</th>
		<th>student m3 marks</th>
		<th>student total marks</th>
		<th>student percentage</th>
		<th>student grade</th>
		<th><a href="./register">ADD</a></th>
	</tr>


<c:forEach var="s" items="${students}" >
<tr>
	
        <td><c:out value="${s.stdid}"/></td>
        <td><c:out value="${s.stdname}"/></td>
        <td><c:out value="${s.stdmobno}"/></td>
        <td><c:out value="${s.stdemailid}"/></td>
        <td><c:out value="${s.stdm1marks}"/></td>
        <td><c:out value="${s.stdm2marks}"/></td>
        <td><c:out value="${s.stdm3marks}"/></td>
        <td><c:out value="${s.stdtotalmarkssecured}"/></td>
        <td><c:out value="${s.stdpercentage}"/></td>
        <td><c:out value="${s.stdgrade}"/></td>
        <td><a href="./delete/${s.stdid}">Del</a></td>
        <td><a href="./edit/${s.stdid}">Edit</a></td>
    </tr>
</tr>
</c:forEach>
</table>
</body>
</html>