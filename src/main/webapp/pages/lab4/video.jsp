<%@ page pageEncoding="utf-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Tìm kiếm Video</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background-color: #f4f7f6;
            margin: 0;
            padding: 20px;
            display: flex;
            flex-direction: column;
            align-items: center;
        }
        h2 { color: #333; border-bottom: 3px solid #3498db; padding-bottom: 10px; }

        /* Style cho Form tìm kiếm */
        .search-box {
            background: white;
            padding: 15px;
            border-radius: 8px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.05);
            display: flex;
            gap: 10px;
            margin-bottom: 25px;
        }
        input[type="text"] {
            padding: 10px;
            width: 300px;
            border: 1px solid #ccc;
            border-radius: 4px;
        }
        button {
            padding: 10px 20px;
            background: #3498db;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        button:hover { background: #2980b9; }

        /* Style cho Table */
        table {
            width: 100%;
            max-width: 800px;
            border-collapse: collapse;
            background: white;
            box-shadow: 0 1px 3px rgba(0,0,0,0.1);
            border-radius: 8px;
            overflow: hidden;
        }
        th, td { padding: 15px; text-align: left; border-bottom: 1px solid #eee; }
        th { background-color: #2c3e50; color: white; text-transform: uppercase; font-size: 14px; }
        tr:hover { background-color: #f9f9f9; }

        /* Trạng thái Active */
        .badge {
            padding: 5px 10px;
            border-radius: 15px;
            font-size: 12px;
            font-weight: bold;
        }
        .active { background-color: #d4edda; color: #155724; }
        .inactive { background-color: #f8d7da; color: #721c24; }

        .nav-bar { margin-top: 20px; }
        .nav-bar a {
            text-decoration: none;
            color: #555;
            font-weight: bold;
            padding: 8px 15px;
            background: white;
            border-radius: 20px;
            margin: 0 5px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
            transition: 0.3s;
        }
        .nav-bar a:hover { background: #3498db; color: white; }
    </style>
</head>
<body>
<div style="background: #eee; padding: 10px; text-align: right;">
    <c:if test="${not empty sessionScope.user}">
        Xin chào, <b>${sessionScope.user.fullname}</b>
        <a href="<c:url value='/lab4/login?action=logout'/>">Đăng xuất</a>
    </c:if>
    <c:if test="${empty sessionScope.user}">
        <a href="<c:url value='/lab4/login'/>">Đăng nhập</a>
    </c:if>
</div>
<h2>DANH SÁCH VIDEO</h2>

<form action="<c:url value='/lab4/video'/>" method="get" class="search-box">
    <input name="keyword" value="${keyword}" placeholder="Nhập tiêu đề video cần tìm...">
    <button>Tìm kiếm</button>
</form>

<table>
    <thead>
    <tr>
        <th>Mã Video</th>
        <th>Tiêu đề</th>
        <th style="text-align: center;">Trạng thái</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="v" items="${videos}">
        <tr>
            <td style="color: #7f8c8d; font-weight: bold;">${v.id}</td>
            <td style="color: #2c3e50; font-weight: 600;">${v.title}</td>
            <td style="text-align: center;">
                        <span class="badge ${v.active ? 'active' : 'inactive'}">
                                ${v.active ? 'Đang hiện' : 'Đã ẩn'}
                        </span>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty videos}">
        <tr>
            <td colspan="3" style="text-align: center; color: #999; padding: 20px;">
                Không tìm thấy video nào phù hợp!
            </td>
        </tr>
    </c:if>
    </tbody>
</table>

<div class="nav-bar">
    <a href="<c:url value='/lab4/login'/>">← Đăng Xuất</a>
    <a href="<c:url value='/lab4/report'/>">Xem Báo Cáo →</a>
</div>
</body>
<footer style="margin-top: 30px">
    Số lượt truy cập: ${applicationScope.visitors}
</footer>
</html>