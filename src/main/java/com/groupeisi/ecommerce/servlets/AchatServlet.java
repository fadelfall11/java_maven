package com.groupeisi.ecommerce.servlets;

import com.groupeisi.ecommerce.dto.AchatDTO;
import com.groupeisi.ecommerce.dto.ProduitDTO;
import com.groupeisi.ecommerce.dto.UserDTO;
import com.groupeisi.ecommerce.services.IAchatService;
import com.groupeisi.ecommerce.services.IProduitService;
import com.groupeisi.ecommerce.services.IUserService;
import com.groupeisi.ecommerce.services.impl.AchatService;
import com.groupeisi.ecommerce.services.impl.ProduitService;
import com.groupeisi.ecommerce.services.impl.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet("/achats/*")
public class AchatServlet extends HttpServlet {

    private final IAchatService achatService = new AchatService();
    private final IProduitService produitService = new ProduitService();
    private final IUserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            list(req, resp);
        } else if (pathInfo.equals("/add")) {
            req.setAttribute("achat", new AchatDTO());
            req.setAttribute("produits", produitService.getAll());
            req.setAttribute("users", userService.getAll());
            req.getRequestDispatcher("/WEB-INF/jsp/achats/form.jsp").forward(req, resp);
        } else if (pathInfo.equals("/edit")) {
            String idParam = req.getParameter("id");
            if (idParam != null) {
                Long id = Long.parseLong(idParam);
                AchatDTO achat = achatService.get(id);
                if (achat != null) {
                    req.setAttribute("achat", achat);
                    req.setAttribute("produits", produitService.getAll());
                    req.setAttribute("users", userService.getAll());
                    req.getRequestDispatcher("/WEB-INF/jsp/achats/form.jsp").forward(req, resp);
                    return;
                }
            }
            resp.sendRedirect(req.getContextPath() + "/achats");
        } else if (pathInfo.equals("/delete")) {
            String idParam = req.getParameter("id");
            if (idParam != null) {
                achatService.remove(Long.parseLong(idParam));
            }
            resp.sendRedirect(req.getContextPath() + "/achats");
        } else {
            list(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String idParam = req.getParameter("id");
        String dateStr = req.getParameter("dateP");
        String quantityParam = req.getParameter("quantity");
        String productIdParam = req.getParameter("productId");
        String userIdParam = req.getParameter("userId");
        AchatDTO dto = new AchatDTO();
        try {
            if (dateStr != null && !dateStr.isEmpty()) {
                dto.setDateP(new SimpleDateFormat("yyyy-MM-dd").parse(dateStr));
            } else {
                dto.setDateP(new Date());
            }
        } catch (Exception e) {
            dto.setDateP(new Date());
        }
        dto.setQuantity(quantityParam != null && !quantityParam.isEmpty() ? Double.parseDouble(quantityParam) : 0);
        if (productIdParam != null && !productIdParam.isEmpty()) {
            dto.setProductId(Long.parseLong(productIdParam));
        }
        if (userIdParam != null && !userIdParam.isEmpty()) {
            dto.setUserId(Long.parseLong(userIdParam));
        }
        if (idParam != null && !idParam.isEmpty()) {
            dto.setId(Long.parseLong(idParam));
            achatService.update(dto);
        } else {
            achatService.save(dto);
        }
        resp.sendRedirect(req.getContextPath() + "/achats");
    }

    private void list(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<AchatDTO> achats = achatService.getAll();
        req.setAttribute("achats", achats);
        req.getRequestDispatcher("/WEB-INF/jsp/achats/list.jsp").forward(req, resp);
    }
}
