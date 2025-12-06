<%@ page pageEncoding="utf-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Chat JSON (Có màu sắc)</title>
    <style>
        .msg-join { color: green; font-style: italic; font-size: 0.9em; }
        .msg-leave { color: red; font-style: italic; font-size: 0.9em; }
        .msg-chat { margin: 5px 0; }
        .sender { font-weight: bold; color: #007bff; }
        #client-count { font-size: 1.2em; color: #d63384; font-weight: bold; }
    </style>
</head>
<body>
<h2>Phòng Chat JSON</h2>
<div>Số người đang online: <span id="client-count">0</span></div>

<div id="messages" style="height: 300px; border: 1px solid #ccc; overflow-y: scroll; padding: 10px; margin: 10px 0; background: #fff;"></div>

<input type="text" id="messageInput" placeholder="Nhập tin nhắn..." style="width: 300px;">
<button onclick="send()">Gửi</button>

<script>
    var websocket = null;
    var username = null;

    // Vòng lặp hỏi tên cho đến khi nhập thì thôi
    while (username === null || username.trim() === "") {
        username = prompt("Vui lòng nhập tên hiển thị của bạn:");
    }

    var wsUrl = "ws://" + document.location.host + "${pageContext.request.contextPath}/json/chat/" + username;
    websocket = new WebSocket(wsUrl);

    websocket.onopen = function() {
        console.log("Connected to server as " + username);
    };

    websocket.onmessage = function(event) {
        var msg = JSON.parse(event.data); // Chuyển JSON thành Object
        var content = "";

        if (msg.type === 0) { // Join
            content = "<div class='msg-join'>➡ <b>" + msg.sender + "</b> " + msg.text + "</div>";
        } else if (msg.type === 1) { // Leave
            content = "<div class='msg-leave'>⬅ <b>" + msg.sender + "</b> " + msg.text + "</div>";
        } else if (msg.type === 2) { // Chat
            content = "<div class='msg-chat'><span class='sender'>" + msg.sender + ":</span> " + msg.text + "</div>";
        } else if (msg.sender === "System") { // Lỗi hệ thống (ví dụ trùng tên)
            alert(msg.text);
        }

        var output = document.getElementById('messages');
        output.innerHTML += content;
        output.scrollTop = output.scrollHeight;

        if(msg.count) {
            document.getElementById('client-count').innerText = msg.count;
        }
    };

    function send() {
        var input = document.getElementById("messageInput");
        if(input.value.trim() !== "") {
            var msg = {
                sender: username,
                text: input.value,
                type: 2
            };
            websocket.send(JSON.stringify(msg));
            input.value = "";
            input.focus();
        }
    }
</script>
</body>
</html>