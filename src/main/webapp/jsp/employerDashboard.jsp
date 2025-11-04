<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employer Dashboard</title>
</head>
<body>
<h2>Welcome, Employer!</h2>
<p><a href="logout.action">Logout</a></p>

<h3>Post a Job</h3>
<s:form action="postJob" method="post">
    <s:textfield name="title" label="Job Title"/>
    <s:textfield name="company" label="Company"/>
    <s:textarea name="description" label="Description"/>
    <s:textfield name="location" label="Location"/>
    <s:textfield name="salary" label="Salary"/>
    <s:submit value="Post Job"/>
</s:form>

<h3>Your Posted Jobs</h3>
<p>job count : <s:property value="jobList.size()"/></p>

<s:iterator value="jobList">
    <p>
        <b><s:property value="title"/> - <s:property value="location"/>  
        | <a href="jobApplications.action?jobId=<s:property value='id'/>">View Applications</a>
    </p>
</s:iterator>

<s:actionmessage/>
<s:actionerror/>

</body>
</html>


