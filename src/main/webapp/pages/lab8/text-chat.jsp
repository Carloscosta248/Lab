<%@ page pageEncoding="utf-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Chat Text</title>
    <style>
        #message { height: 300px; border: 1px; solid: #ccc; overflow-y: scroll; padding: 10px; margin-bottom: 10px; background: #f9f9f9;}
        .msg-line { border-bottom: 1px solid #eee; padding: 5px 0;}
    </style>
</head>
<body>
    <h2>Chat Room</h2>

    <div id="messages"></div>

    <input type="text" id="username" placegolder="Name..." value="User<%= (int)(Math.random()*100)%>" style="width: 100px;">
    <input type="text" id="messageInput" placeholder="Nhap tin nhan..." style="width: 300px;">

    <script>
        var websocket = null;

        //tao connect websocket
        //DUNG ws:// thay vi http:// va lay chuan context path
        var wsUrl = "ws://" + document.location.host + "${pageContext.request.contextPath}/text/chat}"
        websocket = new WebSocket(wsUrl);

        websocket.onopen = function() {
            logMessage("<i>---Đã kết n tới máy chủ chat---</i>");
        };

        function send() {
            var username = document.getElementById("username").value;
            var input = document.getElementById("messageInput");
            if(input.value.trim() !== "") {
                var text = username + ": " + input.value;
                websocket.send(text);
                input.value ="";
                input.focus();
            }
        }

        function logMessage(msg) {
            var messagesDiv = document.getElementById("messages");
            messagesDiv.innerHTML += "<div class='msg-line'>" + msg + "</div>";
            messagesDiv.scrollTop = messagesDiv.scrollHeight;
        }
    </script>
</body>
</html>