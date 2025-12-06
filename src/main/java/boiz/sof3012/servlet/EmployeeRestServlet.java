package boiz.sof3012.servlet;

import boiz.sof3012.models.Employee;
import boiz.sof3012.utils.RestIO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/employees/*")
public class EmployeeRestServlet extends HttpServlet {

    // Dữ liệu giả lập (Map) thay vì Database
    private Map<String, Employee> map = new HashMap<>();

    @Override
    public void init() {
        map.put("NV01", new Employee("NV01", "Nguyễn Văn A", true, 500.0));
        map.put("NV02", new Employee("NV02", "Trần Thị B", false, 1500.0));
    }

    // GET: Lấy danh sách hoặc 1 người
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            RestIO.writeObject(resp, map.values()); // Trả về list
        } else {
            String id = pathInfo.substring(1);
            RestIO.writeObject(resp, map.get(id)); // Trả về 1 người
        }
    }

    // POST: Thêm mới
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Employee emp = RestIO.readObject(req, Employee.class);
        map.put(emp.getId(), emp);
        RestIO.writeObject(resp, emp);
    }

    // PUT: Cập nhật
    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getPathInfo().substring(1);
        Employee emp = RestIO.readObject(req, Employee.class);
        map.put(id, emp);
        RestIO.writeObject(resp, emp);
    }

    // DELETE: Xóa
    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getPathInfo().substring(1);
        map.remove(id);
        resp.getWriter().write("{}");
    }
}