<%@ page pageEncoding="utf-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Video Yêu Thích - Bài 3</title>
    <style>
        body { font-family: sans-serif; margin: 20px; }
        h1, h2 { color: #333; }
        .user-header { color: #007bff; font-size: 1.5em; margin-bottom: 20px; }
        .video-list { list-style: none; padding: 0; }
        .video-item { border-bottom: 1px dashed #ccc; padding: 10px 0; display: flex; justify-content: space-between; align-items: center;}
        .video-item:last-child { border-bottom: none; }
        .video-title { font-size: 1.1em; font-weight: bold; flex-grow: 1; }
        .like-date { font-size: 0.9em; color: #666; width: 150px; text-align: right; }
    </style>
</head>
<body>
<h1>CÁC VIDEO ĐÃ YÊU THÍCH (BÀI 3)</h1>

<div class="user-header">${user.fullname}</div>

<h2>Các video đã yêu thích</h2>

<ul class="video-list">
    <c:choose>
        <c:when test="${not empty favorites}">
            <c:forEach var="f" items="${favorites}">
                <li class="video-item">
                    <div class="video-title">${f.video.title}</div>
                    <div class="like-date">
                        Ngày thích:
                        <fmt:formatDate value="${f.likeDate}" pattern="dd/MM/yyyy"/>
                    </div>
                </li>
            </c:forEach>
        </c:when>
        <c:otherwise>
            <li>Người dùng ${user.fullname} chưa có video yêu thích nào.</li>
        </c:otherwise>
    </c:choose>
</ul>
</body>
</html>