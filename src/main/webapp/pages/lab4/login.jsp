<%@ page pageEncoding="utf-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Đăng Nhập Hệ Thống</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: white;
            height: 100vh;
            margin: 0;
            display: flex;
            justify-content: center;
            align-items: center;
        }
        .login-container {
            background: white;
            padding: 40px;
            border-radius: 10px;
            box-shadow: 0 15px 25px rgba(0,0,0,0.2);
            width: 100%;
            max-width: 400px;
            text-align: center;
        }
        h2 {
            margin-bottom: 20px;
            color: #333;
            text-transform: uppercase;
            letter-spacing: 1px;
        }
        .message {
            margin-bottom: 15px;
            font-weight: bold;
            font-size: 14px;
        }
        .form-group {
            margin-bottom: 20px;
            text-align: left;
        }
        label {
            display: block;
            margin-bottom: 5px;
            color: #666;
            font-size: 14px;
        }
        input {
            width: 100%;
            padding: 12px;
            border: 1px solid #ddd;
            border-radius: 5px;
            box-sizing: border-box; /* Quan trọng để không vỡ layout */
            transition: border 0.3s;
        }
        input:focus {
            border-color: green;
            outline: none;
        }
        button {
            width: 100%;
            padding: 12px;
            background: yellow;
            color: white;
            border: none;
            border-radius: 5px;
            font-size: 16px;
            font-weight: bold;
            cursor: pointer;
            transition: background 0.3s;
        }
        button:hover {
            background: orange;
        }
        .nav-links {
            margin-top: 20px;
            font-size: 14px;
        }
        .nav-links a {
            color: #667eea;
            text-decoration: none;
            margin: 0 10px;
        }
        .nav-links a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>
<div class="login-container">
    <h2>Welcome Back</h2>

    <div class="message" style="color: ${message.contains('thành công') ? 'green' : 'red'}">
        ${message}
    </div>

    <form action="<c:url value='/lab4/login'/>" method="post">
        <div class="form-group">
            <label>Username hoặc Email</label>
            <input name="id" type="text" required placeholder="Nhập ID hoặc Email của bạn">
        </div>

        <div class="form-group">
            <label>Mật khẩu</label>
            <input name="password" type="password" required placeholder="Nhập mật khẩu">
        </div>

        <button type="submit">ĐĂNG NHẬP</button>
    </form>

    <div class="nav-links">
        <a href="<c:url value='/lab4/video'/>">Xem Video</a> •
        <a href="<c:url value='/lab4/report'/>">Xem Báo Cáo</a>
    </div>
</div>
</body>
</html>