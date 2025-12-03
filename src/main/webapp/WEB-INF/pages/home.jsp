<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h1>Task Manager</h1>

<!-- Add Task Form -->
<h2>Add New Task</h2>
<form action="addTask" method="post">
    <label>Title:</label>
    <input type="text" name="title" required><br><br>

    <label>Description:</label>
    <textarea name="description" required></textarea><br><br>

    <button type="submit">Add Task</button>
</form>

<hr>

<!-- Active Task List -->
<h2>Active Tasks</h2>

<table border="1" cellpadding="8">
    <tr>
        <th>ID</th>
        <th>Title</th>
        <th>Description</th>
        <th>Action</th>
    </tr>

    <c:forEach var="t" items="${list}">
        <tr>
            <td>${t.id}</td>
            <td>${t.title}</td>
            <td>${t.description}</td>
            <td>
                <a href="completeTask/${t.id}">Mark Completed</a>
            </td>
        </tr>
    </c:forEach>
</table>

<br>
<a href="history">View Task History</a>
