<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Available Jobs</title>
</head>
<body>
<h2>Available Jobs</h2>

<p><a href="jobSeekerDashboard.action">Back to Dashboard</a></p>
<p><a href="myApplications.action">My Applications</a></p>

<s:iterator value="jobList">
    <div style="border:1px solid #aaa; margin:10px; padding:10px;">
        <b>Title</b><s:property value="title"/><br/>
        <b>Company</b><s:property value="company"/></br>
        <b>Location:</b> <s:property value="location"/> <br/>
        <b>Salary:</b> <s:property value="salary"/> <br/><br/>

        
        <a href="apply.action?jobId=<s:property value='id'/>">Apply</a>
    </div>
</s:iterator>

<s:actionmessage/>
<s:actionerror/>

</body>
</html>


