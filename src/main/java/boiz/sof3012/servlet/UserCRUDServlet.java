package boiz.sof3012.servlet;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

// Đã đổi sang jakarta.servlet
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.commons.beanutils.BeanUtils;

import boiz.sof3012.dao.UserDAO;
import boiz.sof3012.dao.impl.UserDAOImpl;
import boiz.sof3012.models.User;

public class UserCRUDServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("utf-8");
        resp.setCharacterEncoding("utf-8");

        UserDAO dao = new UserDAOImpl();
        User form = new User();
        String message = "";

        try {
            BeanUtils.populate(form, req.getParameterMap());
        } catch (Exception e) {
            message = "Lỗi BeanUtils!";
        }

        String path = req.getServletPath();

        if (path.contains("edit")) {
            String id = req.getPathInfo().substring(1);
            form = dao.findById(id);
            message = "Hiệu chỉnh user: " + id;
        } else if (path.contains("create")) {
            dao.create(form);
            message = "Thêm mới thành công!";
            form = new User();
        } else if (path.contains("update")) {
            dao.update(form);
            message = "Cập nhật thành công!";
        } else if (path.contains("delete")) {
            dao.deleteById(form.getId());
            message = "Xóa thành công!";
            form = new User();
        } else if (path.contains("reset")) {
            form = new User();
            message = "Đã làm mới form.";
        }

        List<User> list = dao.findAll();

        req.setAttribute("message", message);
        req.setAttribute("user", form);
        req.setAttribute("users", list);
        req.getRequestDispatcher("/pages/user-crud.jsp").forward(req, resp);
    }
}