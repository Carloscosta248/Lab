<%@ page pageEncoding="utf-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Danh sách tất cả Video Yêu Thích - Bài 4</title>
    <style>
        body { font-family: sans-serif; margin: 20px; }
        h2 { color: #333; border-bottom: 2px solid #ccc; padding-bottom: 5px; }
        table { width: 80%; border-collapse: collapse; margin-top: 15px; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: left; }
        th { background-color: #f2f2f2; }
    </style>
</head>
<body>
<h2>DANH SÁCH TẤT CẢ VIDEO ĐÃ YÊU THÍCH</h2>
<br>
<h3>Tìm Kiếm</h3>
<form action="${pageContext.request.contextPath}/all-favorites" method="post">
    <input type="text" name="userId" placeholder="Nhập tài khoản người dùng">
    <button type="submit">Tìm</button>
</form>
<table>
    <thead>
    <tr>
        <th>User ID</th>
        <th>Video Title</th>
        <th>Người thích</th>
        <th>Ngày thích</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="f" items="${favorites}">
        <tr>
            <td>${f.user.id}</td>
            <td>${f.video.title}</td>

            <td>${f.user.fullname}</td>

            <td><fmt:formatDate value="${f.likeDate}" pattern="dd/MM/yyyy"/></td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<c:if test="${empty favorites}">
    <p>Chưa có video nào được yêu thích.</p>
</c:if>
</body>
</html>