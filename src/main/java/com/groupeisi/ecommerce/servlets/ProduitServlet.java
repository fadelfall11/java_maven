package com.groupeisi.ecommerce.servlets;

import com.groupeisi.ecommerce.dto.ProduitDTO;
import com.groupeisi.ecommerce.dto.UserDTO;
import com.groupeisi.ecommerce.services.IProduitService;
import com.groupeisi.ecommerce.services.IUserService;
import com.groupeisi.ecommerce.services.impl.ProduitService;
import com.groupeisi.ecommerce.services.impl.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/produits/*")
public class ProduitServlet extends HttpServlet {

    private final IProduitService produitService = new ProduitService();
    private final IUserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        if (pathInfo == null || pathInfo.equals("/")) {
            list(req, resp);
        } else if (pathInfo.equals("/add")) {
            req.setAttribute("produit", new ProduitDTO());
            req.setAttribute("users", userService.getAll());
            req.getRequestDispatcher("/WEB-INF/jsp/produits/form.jsp").forward(req, resp);
        } else if (pathInfo.equals("/edit")) {
            String idParam = req.getParameter("id");
            if (idParam != null) {
                Long id = Long.parseLong(idParam);
                ProduitDTO produit = produitService.get(id);
                if (produit != null) {
                    req.setAttribute("produit", produit);
                    req.setAttribute("users", userService.getAll());
                    req.getRequestDispatcher("/WEB-INF/jsp/produits/form.jsp").forward(req, resp);
                    return;
                }
            }
            resp.sendRedirect(req.getContextPath() + "/produits");
        } else if (pathInfo.equals("/delete")) {
            String idParam = req.getParameter("id");
            if (idParam != null) {
                produitService.remove(Long.parseLong(idParam));
            }
            resp.sendRedirect(req.getContextPath() + "/produits");
        } else {
            list(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String idParam = req.getParameter("id");
        String ref = req.getParameter("ref");
        String name = req.getParameter("name");
        String stockParam = req.getParameter("stock");
        String userIdParam = req.getParameter("userId");
        ProduitDTO dto = new ProduitDTO();
        dto.setRef(ref);
        dto.setName(name);
        dto.setStock(stockParam != null && !stockParam.isEmpty() ? Double.parseDouble(stockParam) : 0);
        if (userIdParam != null && !userIdParam.isEmpty()) {
            dto.setUserId(Long.parseLong(userIdParam));
        }

        try {
            if (idParam != null && !idParam.isEmpty()) {
                dto.setId(Long.parseLong(idParam));
                produitService.update(dto);
            } else {
                produitService.save(dto);
            }
            resp.sendRedirect(req.getContextPath() + "/produits");
        } catch (IllegalArgumentException e) {
            if ("REF_EXISTS".equals(e.getMessage())) {
                req.setAttribute("error", "La référence existe déjà. Veuillez en choisir une autre.");
                req.setAttribute("produit", dto);
                req.setAttribute("users", userService.getAll());
                req.getRequestDispatcher("/WEB-INF/jsp/produits/form.jsp").forward(req, resp);
                return;
            }
            throw e;
        }
    }

    private void list(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<ProduitDTO> produits = produitService.getAll();
        req.setAttribute("produits", produits);
        req.getRequestDispatcher("/WEB-INF/jsp/produits/list.jsp").forward(req, resp);
    }
}
