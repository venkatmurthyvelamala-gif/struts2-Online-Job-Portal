<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
    <h2>Welcome, Admin</h2>

    <nav>
        <a href="listJobs.action">View All Jobs</a> |
        <a href="jobApplications.action">View Applications</a> |
        <a href="logout.action">Logout</a>
    </nav>

    <hr/>

    <h3>Manage Employers</h3>
    <table border="1" cellpadding="6">
        <tr>
            <th>Employer ID</th>
            <th>Company Name</th>
            <th>Email</th>
            <th>Status</th>
            <th>Action</th>
        </tr>

        <!-- Example static data; you can later replace with s:iterator -->
        <tr>
            <td>101</td>
            <td>TechNova Pvt Ltd</td>
            <td>hr@technova.com</td>
            <td>Pending</td>
            <td>
                <form action="approveEmployer.action" method="post">
                    <input type="hidden" name="employerId" value="101"/>
                    <input type="submit" value="Approve"/>
                </form>
            </td>
        </tr>

        <tr>
            <td>102</td>
            <td>Innova Systems</td>
            <td>jobs@innova.com</td>
            <td>Approved</td>
            <td>
                <form action="deactivateEmployer.action" method="post">
                    <input type="hidden" name="employerId" value="102"/>
                    <input type="submit" value="Deactivate"/>
                </form>
            </td>
        </tr>
    </table>

    <hr/>

    <h3>System Overview</h3>
    <ul>
        <li>Total Registered Employers: <b>12</b></li>
        <li>Total Job Seekers: <b>120</b></li>
        <li>Jobs Posted: <b>85</b></li>
        <li>Applications Submitted: <b>230</b></li>
    </ul>

    <hr/>

    <footer>
        <p>&copy; 2025 Online Job Portal | Admin Panel</p>
    </footer>

</body>
</html>


