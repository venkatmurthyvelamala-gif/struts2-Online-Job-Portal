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
<h2>Apply for Job</h2>

<!-- Optional: show job info if your action puts "job" on the value stack -->
<s:if test="%{job != null}">
  <p><b>Title:   </b> <s:property value="job.title"/></p>
  <p><b>Company: </b> <s:property value="job.company"/></p>
  <p><b>Location:</b> <s:property value="job.location"/></p>
  <p><b>Salary:  </b> <s:property value="job.salary"/></p>
</s:if>

<!-- If you navigated here with ?jobId=... -->
<s:form action="apply" method="post">
  <!-- Pick up jobId from request parameter -->
  <s:hidden name="jobId" value="%{#parameters.jobId[0]}"/>
  <s:submit value="Confirm Apply"/>
</s:form>

<s:actionmessage/>
<s:actionerror/>
<p><a href="listJobs.action">Back to Jobs</a></p>

</body>
</html>

