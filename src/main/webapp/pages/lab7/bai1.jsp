<%@ page pageEncoding="utf-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Bài 1: AJAX Fetch</title>
</head>
<body>
<h2>Demo Fetch API</h2>
<button onclick="loadUser()">Tải dữ liệu JSON</button>
<h3 id="result" style="color: blue;"></h3>

<script>
    function loadUser() {
        // Gọi đến Servlet
        fetch('${pageContext.request.contextPath}/api/user')
            .then(function(response) {
                return response.json(); // Chuyển text thành Object JS
            })
            .then(function(data) {
                console.log(data); // Xuất ra console
                // Hiển thị lên màn hình
                document.getElementById("result").innerText =
                    "Họ tên: " + data.hoTen + " - Lương: " + data.luong;
            })
            .catch(function(err) {
                console.error("Lỗi:", err);
            });
    }
</script>
</body>
</html>