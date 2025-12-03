<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h2>Completed Tasks</h2>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Title</th>
        <th>Description</th>
        <th>Status</th>
    </tr>

    <c:forEach var="t" items="${history}">
        <tr>
            <td>${t.id}</td>
            <td>${t.title}</td>
            <td>${t.description}</td>
            <td>${t.status}</td>
        </tr>
    </c:forEach>
</table>

<br>
<a href="home">Go Back</a>
