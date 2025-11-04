<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Job Seeker Dashboard</title>
</head>
<body>
<h2>Welcome, Job Seeker!</h2>
<p><a href="../logout.action">Logout</a></p>
<p><a href="../listJobs.action">View All Jobs</a> | <a href="../myApplications.action">My Applications</a></p>

<s:actionmessage/>

</body>
</html>

