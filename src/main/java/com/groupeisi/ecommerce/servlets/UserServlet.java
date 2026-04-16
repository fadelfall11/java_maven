package com.groupeisi.ecommerce.servlets;

import com.groupeisi.ecommerce.dto.UserDTO;
import com.groupeisi.ecommerce.services.IUserService;
import com.groupeisi.ecommerce.services.impl.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/users/*")
public class UserServlet extends HttpServlet {

    private final IUserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            list(req, resp);
        } else if (pathInfo.equals("/add")) {
            req.setAttribute("user", new UserDTO());
            req.getRequestDispatcher("/WEB-INF/jsp/users/form.jsp").forward(req, resp);
        } else if (pathInfo.equals("/edit")) {
            String idParam = req.getParameter("id");
            if (idParam != null) {
                Long id = Long.parseLong(idParam);
                UserDTO user = userService.get(id);
                if (user != null) {
                    req.setAttribute("user", user);
                    req.getRequestDispatcher("/WEB-INF/jsp/users/form.jsp").forward(req, resp);
                    return;
                }
            }
            resp.sendRedirect(req.getContextPath() + "/users");
        } else if (pathInfo.equals("/delete")) {
            String idParam = req.getParameter("id");
            if (idParam != null) {
                userService.remove(Long.parseLong(idParam));
            }
            resp.sendRedirect(req.getContextPath() + "/users");
        } else {
            list(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String idParam = req.getParameter("id");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        UserDTO dto = new UserDTO();
        dto.setEmail(email);
        dto.setPassword(password);
        if (idParam != null && !idParam.isEmpty()) {
            dto.setId(Long.parseLong(idParam));
            userService.update(dto);
        } else {
            userService.save(dto);
        }
        resp.sendRedirect(req.getContextPath() + "/users");
    }

    private void list(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<UserDTO> users = userService.getAll();
        req.setAttribute("users", users);
        req.getRequestDispatcher("/WEB-INF/jsp/users/list.jsp").forward(req, resp);
    }
}
