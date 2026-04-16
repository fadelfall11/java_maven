package com.groupeisi.ecommerce.servlets;

import com.groupeisi.ecommerce.dto.ProduitDTO;
import com.groupeisi.ecommerce.dto.UserDTO;
import com.groupeisi.ecommerce.dto.VenteDTO;
import com.groupeisi.ecommerce.services.IProduitService;
import com.groupeisi.ecommerce.services.IUserService;
import com.groupeisi.ecommerce.services.IVenteService;
import com.groupeisi.ecommerce.services.impl.ProduitService;
import com.groupeisi.ecommerce.services.impl.UserService;
import com.groupeisi.ecommerce.services.impl.VenteService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet("/ventes/*")
public class VenteServlet extends HttpServlet {

    private final IVenteService venteService = new VenteService();
    private final IProduitService produitService = new ProduitService();
    private final IUserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            list(req, resp);
        } else if (pathInfo.equals("/add")) {
            req.setAttribute("vente", new VenteDTO());
            req.setAttribute("produits", produitService.getAll());
            req.setAttribute("users", userService.getAll());
            req.getRequestDispatcher("/WEB-INF/jsp/ventes/form.jsp").forward(req, resp);
        } else if (pathInfo.equals("/edit")) {
            String idParam = req.getParameter("id");
            if (idParam != null) {
                Long id = Long.parseLong(idParam);
                VenteDTO vente = venteService.get(id);
                if (vente != null) {
                    req.setAttribute("vente", vente);
                    req.setAttribute("produits", produitService.getAll());
                    req.setAttribute("users", userService.getAll());
                    req.getRequestDispatcher("/WEB-INF/jsp/ventes/form.jsp").forward(req, resp);
                    return;
                }
            }
            resp.sendRedirect(req.getContextPath() + "/ventes");
        } else if (pathInfo.equals("/delete")) {
            String idParam = req.getParameter("id");
            if (idParam != null) {
                venteService.remove(Long.parseLong(idParam));
            }
            resp.sendRedirect(req.getContextPath() + "/ventes");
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
        VenteDTO dto = new VenteDTO();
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
            venteService.update(dto);
        } else {
            venteService.save(dto);
        }
        resp.sendRedirect(req.getContextPath() + "/ventes");
    }

    private void list(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<VenteDTO> ventes = venteService.getAll();
        req.setAttribute("ventes", ventes);
        req.getRequestDispatcher("/WEB-INF/jsp/ventes/list.jsp").forward(req, resp);
    }
}
