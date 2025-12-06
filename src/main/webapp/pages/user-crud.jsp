<%@ page pageEncoding="utf-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>User CRUD (Jakarta)</title>
    <style>
        /* CSS không thay đổi */
        body { font-family: sans-serif; margin: 20px; }
        form { border: 1px solid #ccc; padding: 15px; border-radius: 5px; max-width: 500px; }
        .form-group { margin-bottom: 10px; display: flex; align-items: center; }
        .form-group label { width: 100px; font-weight: bold; }
        .form-group input[type=text], .form-group input[type=password],
        .form-group input[type=email] { flex-grow: 1; padding: 5px; border: 1px solid #ccc; border-radius: 3px; }
        .form-actions button { margin-right: 5px; padding: 8px 15px; cursor: pointer; }
        table { width: 100%; border-collapse: collapse; margin-top: 15px; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #f2f2f2; }
        i { color: green; font-weight: bold; }
    </style>
</head>
<body>
<i>${message}</i>
<c:url var="url" value="/user/crud"/>

<h2>👤 USER MANAGEMENT FORM</h2>
<form method="post">
    <div class="form-group">
        <label>Id:</label>
        <input name="id" type="text" value="${user.id}" ${not empty user.id ? 'readonly' : ''} required>
    </div>
    <div class="form-group">
        <label>Password:</label>
        <input name="password" type="password" value="${user.password}" required>
    </div>
    <div class="form-group">
        <label>Fullname:</label>
        <input name="fullname" type="text" value="${user.fullname}" required>
    </div>
    <div class="form-group">
        <label>Email:</label>
        <input name="email" type="email" value="${user.email}" required>
    </div>
    <div class="form-group">
        <label>Admin Role:</label>
        <div>
            <input name="admin" type="radio" value="true" ${user.admin?'checked':''}> Admin
            <input name="admin" type="radio" value="false" ${!user.admin?'checked':''}> User
        </div>
    </div>

    <hr>
    <div class="form-actions">
        <button formaction="${url}/create">Create</button>
        <button formaction="${url}/update">Update</button>
        <button formaction="${url}/delete">Delete</button>
        <button formaction="${url}/reset">Reset</button>
    </div>
</form>
<a href="${pageContext.request.contextPath}/all-favorites">Favorite</a>

<hr>

<h2>USER LIST</h2>
<table>
    <thead>
    <tr>
        <th>Id</th>
        <th>Fullname</th>
        <th>Email</th>
        <th>Role</th>
        <th>Actions</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="u" items="${users}">
        <tr>
            <td>${u.id}</td>
            <td>${u.fullname}</td>
            <td>${u.email}</td>
            <td>${u.admin?'Admin':'User'}</td>
            <td>
                <a href="${url}/edit/${u.id}">Edit</a>
                <a href="${url}/delete/${u.id}">Delete</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>