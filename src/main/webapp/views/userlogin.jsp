<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

</head>
<body>
<form:form action="userCredentialValidation" modelAttribute="userForm" method="POST">
${msg }
<table>

<tr>
<td>User Name :</td>
<td>
<form:input path="userName"/>
</td>
</tr>

<tr>
<td>User Login :</td>
<td>
<form:input path="loginID"/>
</td>
</tr>

<tr>
<td>Password : </td>
<td>
<form:password path="password"/>
</td>
</tr>

<tr>
<td>
<input type="submit" value="Login">
</td>
</tr>
</table>
<!--<form:button>Login</form:button>-->

</form:form>
</body>
</html>