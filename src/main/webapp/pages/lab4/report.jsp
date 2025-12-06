<%@ page pageEncoding="utf-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Báo Cáo Thống Kê</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background-color: #e9ecef;
            margin: 0;
            padding: 20px;
            display: flex;
            flex-direction: column;
            align-items: center;
        }
        .container {
            width: 100%;
            max-width: 900px;
            background: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.08);
        }
        h2 {
            text-align: center;
            color: #2c3e50;
            margin-bottom: 30px;
            border-left: 5px solid #e67e22;
            padding-left: 15px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-bottom: 20px;
        }
        th {
            background-color: #e67e22;
            color: white;
            padding: 12px;
            text-align: left;
        }
        td {
            padding: 12px;
            border-bottom: 1px solid #eee;
            color: #555;
        }
        tr:nth-child(even) { background-color: #fdfdfd; }
        tr:hover { background-color: #fff3e0; }

        .highlight {
            font-weight: bold;
            color: #d35400;
        }
        .date-col {
            font-family: 'Consolas', monospace;
            color: #7f8c8d;
        }

        .btn-back {
            display: inline-block;
            padding: 10px 20px;
            background-color: #95a5a6;
            color: white;
            text-decoration: none;
            border-radius: 4px;
            margin-top: 10px;
            transition: 0.3s;
        }
        .btn-back:hover { background-color: #7f8c8d; }
    </style>
</head>
<body>
<div class="container">
    <h2>THỐNG KÊ LƯỢT CHIA SẺ VIDEO</h2>

    <table>
        <thead>
        <tr>
            <th>Tiêu đề Video</th>
            <th>Tổng lượt Share</th>
            <th>Ngày Share đầu tiên</th>
            <th>Ngày Share cuối cùng</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="item" items="${reports}">
            <tr>
                <td style="font-weight: 600;">${item.title}</td>
                <td class="highlight" style="text-align: center;">${item.shareCount}</td>
                <td class="date-col">
                    <fmt:formatDate value="${item.firstShare}" pattern="dd/MM/yyyy HH:mm"/>
                </td>
                <td class="date-col">
                    <fmt:formatDate value="${item.lastShare}" pattern="dd/MM/yyyy HH:mm"/>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty reports}">
            <tr>
                <td colspan="4" style="text-align: center; padding: 20px;">Chưa có dữ liệu chia sẻ nào!</td>
            </tr>
        </c:if>
        </tbody>
    </table>

    <div style="text-align: center;">
        <a href="<c:url value='/lab4/video'/>" class="btn-back">← Quay lại tìm kiếm Video</a>
    </div>
</div>
</body>
</html>