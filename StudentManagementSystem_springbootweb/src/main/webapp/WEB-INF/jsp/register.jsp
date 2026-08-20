<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    
    <%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%> 
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<form:form action="save" method="post">
enter student id: <form:input path="stdid"/><br>
enter student name :<form:input path="stdname"/></br>
enter student mobile: <form:input path="stdmobno"/><br/>
enter student emailid : <form:input path="stdemailid"/><br/>
enter student m1 marks:<form:input path="stdm1marks"/><br/>
enter student m2 marks:<form:input path="stdm2marks"/><br/>
enter student m3 marks:<form:input path="stdm3marks"/><br/>
<input type="submit" value="register"> <input type="reset" value="reset"/>
</form:form>


</body>
</html>