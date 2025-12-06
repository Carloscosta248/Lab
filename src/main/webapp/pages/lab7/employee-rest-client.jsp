<%@ page pageEncoding="utf-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Quản lý Nhân viên REST</title>
    <style>
        body { font-family: sans-serif; padding: 20px; }
        input, button { margin: 5px 0; padding: 8px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #ddd; padding: 8px; }
        th { background: #eee; }
    </style>
</head>
<body>
<h2>Quản lý Nhân Viên (SPA)</h2>

<div>
    <input id="id" placeholder="Mã NV (VD: NV03)"> <br>
    <input id="name" placeholder="Họ tên"> <br>
    <input type="radio" name="gender" id="male" value="true" checked> Nam
    <input type="radio" name="gender" id="female" value="false"> Nữ <br>
    <input id="salary" placeholder="Lương" type="number"> <br>

    <button onclick="ctrl.create()">Create</button>
    <button onclick="ctrl.update()">Update</button>
    <button onclick="ctrl.delete()">Delete</button>
    <button onclick="ctrl.reset()">Reset</button>
</div>

<table>
    <thead>
    <tr><th>Id</th><th>Name</th><th>Gender</th><th>Salary</th><th>Action</th></tr>
    </thead>
    <tbody id="list"></tbody>
</table>

<script>
    // URL API (Sử dụng Context Path động của JSP)
    const API_URL = '${pageContext.request.contextPath}/employees';

    var ctrl = {
        // Load danh sách
        loadAll: function() {
            fetch(API_URL)
                .then(resp => resp.json())
                .then(data => this.fillToTable(data));
        },

        // Đổ dữ liệu vào bảng
        fillToTable: function(list) {
            var html = '';
            list.forEach(e => {
                html += '<tr>' +
                    '<td>' + e.id + '</td>' +
                    '<td>' + e.name + '</td>' +
                    '<td>' + (e.gender ? 'Nam' : 'Nữ') + '</td>' +
                    '<td>' + e.salary + '</td>' +
                    '<td><a href="#" onclick="ctrl.edit(\'' + e.id + '\')">Edit</a></td>' +
                    '</tr>';
            });
            document.getElementById("list").innerHTML = html;
        },

        // Lấy 1 người để sửa
        edit: function(id) {
            fetch(API_URL + "/" + id)
                .then(resp => resp.json())
                .then(data => this.setForm(data));
        },

        // Form helper
        getForm: function() {
            return {
                id: document.getElementById("id").value,
                name: document.getElementById("name").value,
                salary: parseFloat(document.getElementById("salary").value),
                gender: document.getElementById("male").checked
            }
        },
        setForm: function(data) {
            document.getElementById("id").value = data.id;
            document.getElementById("name").value = data.name;
            document.getElementById("salary").value = data.salary;
            if(data.gender) document.getElementById("male").checked = true;
            else document.getElementById("female").checked = true;
        },
        reset: function() {
            this.setForm({id:'', name:'', salary:'', gender:true});
        },

        // Các hành động CRUD [cite: 908-937]
        create: function() {
            fetch(API_URL, {
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                body: JSON.stringify(this.getForm())
            }).then(() => { this.loadAll(); this.reset(); });
        },
        update: function() {
            var data = this.getForm();
            fetch(API_URL + "/" + data.id, {
                method: 'PUT',
                headers: {'Content-Type': 'application/json'},
                body: JSON.stringify(data)
            }).then(() => { this.loadAll(); this.reset(); });
        },
        delete: function() {
            var id = document.getElementById("id").value;
            if(confirm("Xóa nhé?")) {
                fetch(API_URL + "/" + id, { method: 'DELETE' })
                    .then(() => { this.loadAll(); this.reset(); });
            }
        }
    };

    // Chạy ngay khi tải trang
    ctrl.loadAll();
</script>
</body>
</html>