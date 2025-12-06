<%@ page pageEncoding="utf-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Trang Test</title>
</head>
<body>
<h2>KẾT QUẢ TRUY CẬP</h2>
<h3>${message}</h3>

<c:if test="${not empty sessionScope.user}">
    <p>Xin chào: <b>${sessionScope.user.fullname}</b> (${sessionScope.user.admin ? 'ADMIN' : 'USER'})</p>
    <a href="<c:url value='/login?action=logout'/>">Đăng xuất</a>
</c:if>

<c:if test="${empty sessionScope.user}">
    <a href="<c:url value='/login'/>">Đăng nhập ngay</a>
</c:if>

<hr>
<h4>Menu Test Nhanh:</h4>
<ul>
    <li><a href="<c:url value='/video/list'/>">Video List (Công khai)</a></li>
    <li><a href="<c:url value='/account/edit-profile'/>">Sửa hồ sơ (Cần Login)</a></li>
    <li><a href="<c:url value='/admin/user'/>">Quản lý User (Cần Admin)</a></li>
</ul>
</body>
</html>