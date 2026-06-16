<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>${empty student ? "Add Student" : "Edit Student"}</title>
</head>
<body>

<h2>${empty student ? "Add New Student" : "Edit Student"}</h2>

<form action="${pageContext.request.contextPath}/students" method="post">

    <!-- Hidden fields to tell the servlet what to do -->
    <input type="hidden" name="action" value="${empty student ? 'insert' : 'update'}">
    <c:if test="${not empty student}">
        <input type="hidden" name="id" value="${student.id}">
    </c:if>

    <table>
        <tr>
            <td>First Name:</td>
            <td><input type="text" name="firstName" value="${student.firstName}" required></td>
        </tr>
        <tr>
            <td>Last Name:</td>
            <td><input type="text" name="lastName" value="${student.lastName}" required></td>
        </tr>
        <tr>
            <td>Email:</td>
            <td><input type="email" name="email" value="${student.email}" required></td>
        </tr>
        <tr>
            <td>Age:</td>
            <td><input type="number" name="age" value="${student.age}" required></td>
        </tr>
        <tr>
            <td colspan="2">
                <button type="submit">${empty student ? "Add Student" : "Save Changes"}</button>
                <a href="${pageContext.request.contextPath}/students">Cancel</a>
            </td>
        </tr>
    </table>

</form>

</body>
</html>