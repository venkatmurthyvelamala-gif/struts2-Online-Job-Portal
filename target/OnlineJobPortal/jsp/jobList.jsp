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
<h2>Job Listings</h2>
<p><a href="jobSeekerDashboard.jsp">Back to Dashboard</a></p>

<s:iterator value="jobList">
    <div style="border:1px solid #aaa; margin:10px; padding:10px;">
        <b><s:property value="title"/></b>  
        <p><s:property value="description"/></p>
        <p>Location: <s:property value="location"/> | Salary: ₹<s:property value="salary"/></p>
        <s:url var="applyUrl" action="applyJob">
            <s:param name="jobId" value="%{id}"/>
        </s:url>
        <a href="<s:property value='%{applyUrl}'/>">Apply</a>
    </div>
</s:iterator>

<s:actionmessage/>
<s:actionerror/>

</body>
</html>


