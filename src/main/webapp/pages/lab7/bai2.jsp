<%@ page pageEncoding="utf-8"%>
<!DOCTYPE html>
<html>
<head><title>Bài 2: Upload Ajax</title></head>
<body>
<h2>Upload File Ajax</h2>
<input type="file" id="fileInput">
<button onclick="uploadFile()">Upload Ngay</button>
<hr>
<pre id="info" style="background: #f4f4f4; padding: 10px;"></pre>

<script>
    function uploadFile() {
        var fileInput = document.getElementById("fileInput");
        if(fileInput.files.length === 0) {
            alert("Chưa chọn file!"); return;
        }

        // Tạo FormData để chứa file
        var formData = new FormData();
        formData.append("file", fileInput.files[0]);

        fetch('${pageContext.request.contextPath}/api/upload', {
            method: 'POST',
            body: formData
        })
            .then(resp => resp.json())
            .then(data => {
                console.log(data);
                document.getElementById("info").innerText = JSON.stringify(data, null, 4);
            })
            .catch(err => console.error(err));
    }
</script>
</body>
</html>