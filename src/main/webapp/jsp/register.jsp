<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>
</head>
<body>
<h2>User Registration</h2>

<s:form action="register" method="post">
    <s:textfield name="username" label="Username"/>
    <s:password name="password" label="Password"/>
    <s:textfield name="email" label="Email"/>
    <s:select name="role" label="Role" list="#{'employer':'Employer','jobseeker':'Job Seeker'}"/>
    <s:submit value="Register"/>
</s:form>

<p><a href="login.action">Already Registered? Login Here</a></p>

<s:actionerror/>
<s:actionmessage/>

</body>
</html>


