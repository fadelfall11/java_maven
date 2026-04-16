package com.groupeisi.ecommerce.servlets;

import com.groupeisi.ecommerce.dto.UserDTO;
import com.groupeisi.ecommerce.repository.IUserRepository;
import com.groupeisi.ecommerce.repository.UserRepository;
import com.groupeisi.ecommerce.services.IUserService;
import com.groupeisi.ecommerce.services.impl.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final IUserService userService = new UserService();
    private final IUserRepository userRepository = new UserRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/jsp/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");

        if (email == null || email.trim().isEmpty() || password == null || password.isEmpty()) {
            req.setAttribute("error", "Veuillez remplir correctement le formulaire d'inscription.");
            req.getRequestDispatcher("/WEB-INF/jsp/register.jsp").forward(req, resp);
            return;
        }

        if (confirmPassword != null && !confirmPassword.equals(password)) {
            req.setAttribute("error", "Les mots de passe ne correspondent pas.");
            req.getRequestDispatcher("/WEB-INF/jsp/register.jsp").forward(req, resp);
            return;
        }

        if (userRepository.findByEmail(email.trim()) != null) {
            req.setAttribute("error", "Cet email existe déjà.");
            req.getRequestDispatcher("/WEB-INF/jsp/register.jsp").forward(req, resp);
            return;
        }

        UserDTO dto = new UserDTO();
        dto.setEmail(email.trim());
        dto.setPassword(password);
        userService.save(dto);

        resp.sendRedirect(req.getContextPath() + "/login?registered=1");
    }
}
