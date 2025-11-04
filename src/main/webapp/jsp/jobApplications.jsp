<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Applications for Job</h2>
<p><a href="employerDashboard.jsp">Back</a></p>

<s:iterator value="applications">
    <div>
        Applicant: <s:property value="jobSeeker.username"/> | Email: <s:property value="jobSeeker.email"/> | Status: <s:property value="status"/>
    </div>
</s:iterator>

</body>
</html>


