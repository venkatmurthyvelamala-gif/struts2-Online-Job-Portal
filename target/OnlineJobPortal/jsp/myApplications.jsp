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
<h2>My Applications</h2>
<p><a href="jobSeekerDashboard.jsp">Back</a></p>

<s:iterator value="applications">
    <div>
        <b>Job:</b> <s:property value="job.title"/> |
        <b>Status:</b> <s:property value="status"/>
    </div>
</s:iterator>

</body>
</html>

