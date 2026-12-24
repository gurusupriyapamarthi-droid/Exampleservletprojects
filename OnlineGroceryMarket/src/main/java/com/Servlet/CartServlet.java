
package com.Servlet;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

import com.dao.ProductDAO;
import com.model.CartItem;
import com.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check login
        if (session == null ||
                session.getAttribute("user") == null) {

            response.sendRedirect("login.jsp");
            return;
        }

        // Get existing cart
        Map<Integer, CartItem> cart =
                (Map<Integer, CartItem>) session.getAttribute("cart");

        if (cart == null) {
            cart = new LinkedHashMap<>();
        }

        String action = request.getParameter("action");

        // REMOVE PRODUCT
        if ("remove".equals(action)) {

            int productId = Integer.parseInt(
                    request.getParameter("productId"));

            cart.remove(productId);

            session.setAttribute("cart", cart);

            response.sendRedirect("cart.jsp");
            return;
        }

        // ADD PRODUCT
        if ("add".equals(action)) {

            int productId = Integer.parseInt(
                    request.getParameter("productId"));

            int quantity = Integer.parseInt(
                    request.getParameter("quantity"));

            if (quantity <= 0) {
                response.sendRedirect("categories.jsp");
                return;
            }

            // Get product from database
            ProductDAO dao = new ProductDAO();

            Product product = dao.getProductById(productId);

            if (product == null) {
                response.sendRedirect("categories.jsp");
                return;
            }

            // Check existing quantity
            CartItem existing = cart.get(productId);

            int totalQuantity = quantity;

            if (existing != null) {
                totalQuantity =
                        existing.getQuantity() + quantity;
            }

            // Check available stock
            if (totalQuantity > product.getStock()) {

                response.sendRedirect(
                        "products?category=" + product.getCategory());

                return;
            }

            // IMPORTANT: Add or update product in cart
            if (existing != null) {
                existing.setQuantity(totalQuantity);
            } else {
                CartItem item = new CartItem(product, quantity);
                cart.put(productId, item);
            }

            // Save cart in session
            session.setAttribute("cart", cart);

            response.sendRedirect("cart.jsp");
            return;
        }

        response.sendRedirect("categories.jsp");
    }
}
