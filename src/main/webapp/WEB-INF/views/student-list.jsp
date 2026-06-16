<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><title>Student List</title></head>
<body>

<h2>Student List</h2>
<a href="${pageContext.request.contextPath}/students?action=new">+ Add New Student</a>

<table border="1" cellpadding="8" cellspacing="0">
    <tr>
        <th>ID</th><th>First Name</th><th>Last Name</th>
        <th>Email</th><th>Age</th><th>Actions</th>
    </tr>

    <c:forEach var="s" items="${students}">
        <tr>
            <td>${s.id}</td>
            <td>${s.firstName}</td>
            <td>${s.lastName}</td>
            <td>${s.email}</td>
            <td>${s.age}</td>
            <td>
                <a href="${pageContext.request.contextPath}/students?action=edit&id=${s.id}">Edit</a>
                &nbsp;|&nbsp;
                <a href="${pageContext.request.contextPath}/students?action=delete&id=${s.id}"
                   onclick="return confirm('Delete this student?')">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>

</body>
</html>