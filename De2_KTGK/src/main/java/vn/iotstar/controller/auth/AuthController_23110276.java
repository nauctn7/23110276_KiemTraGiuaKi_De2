package vn.iotstar.controller.auth;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import vn.iotstar.model.User_23110276;
import vn.iotstar.service.IUserService_23110276;
import vn.iotstar.service.impl.UserServiceImpl_23110276;

@WebServlet(urlPatterns = {"/login", "/register", "/logout"})
public class AuthController_23110276 extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private IUserService_23110276 userService = new UserServiceImpl_23110276();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();
        switch (path) {
            case "/login":
                req.getRequestDispatcher("/views/auth/login.jsp").forward(req, resp);
                break;
            case "/register":
                req.getRequestDispatcher("/views/auth/register.jsp").forward(req, resp);
                break;
            case "/logout":
                HttpSession session = req.getSession(false);
                if (session != null) session.invalidate();
                resp.sendRedirect(req.getContextPath() + "/login");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();

        if ("/login".equals(path)) {
            String email = req.getParameter("email");
            String passwd = req.getParameter("passwd");

            User_23110276 u = userService.findByEmail(email);
            if (u != null && u.getPasswd().equals(passwd)) {
                HttpSession session = req.getSession();
                session.setAttribute("user", u);

                if (u.getIsAdmin() != null && u.getIsAdmin()) {
                    resp.sendRedirect(req.getContextPath() + "/admin");
                } else {
                    resp.sendRedirect(req.getContextPath() + "/home/user");
                }
            } else {
                req.setAttribute("error", "Sai email hoặc mật khẩu!");
                req.getRequestDispatcher("/views/auth/login.jsp").forward(req, resp);
            }
        }

        else if ("/register".equals(path)) {
            String email = req.getParameter("email");
            String fullname = req.getParameter("fullname");
            String passwd = req.getParameter("passwd");

            User_23110276 u = new User_23110276();
            u.setEmail(email);
            u.setFullname(fullname);
            u.setPasswd(passwd);
            u.setIsAdmin(false);

            userService.insert(u);
            resp.sendRedirect(req.getContextPath() + "/login");
        }
    }
}
