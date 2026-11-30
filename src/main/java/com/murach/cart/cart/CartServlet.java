package com.murach.cart.cart;

import com.murach.cart.business.Cart;
import com.murach.cart.business.Product;
import com.murach.cart.business.Item;
import com.murach.cart.data.ProductIO;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class CartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ServletContext sc = getServletContext();

        String action = request.getParameter("action");
        if (action == null) {
            action = "cart";
        }

        String url = "/cartPages/index.jsp";
        if (action.equals("shop")) {
            url = "/cartPages/index.jsp";
        }
        else if (action.equals("cart")) {
            HttpSession session = request.getSession();
            Cart cart = (Cart) session.getAttribute("cart");
            if (cart == null) {
                cart = new Cart();
            }

            String quantityStr = request.getParameter("quantity");
            String productCode = request.getParameter("productCode");

            int quantity;
            try {
                quantity = Integer.parseInt(quantityStr);
                if (quantity < 0) {
                    quantity = 1;
                }
            } catch (NumberFormatException nfe) {
                quantity = 1;
            }

            String path = sc.getRealPath("/WEB-INF/products.txt");
            Product product = ProductIO.getProduct(productCode, path);

            Item newItem = new Item();
            newItem.setQuantity(quantity);
            newItem.setProduct(product);

            if (quantity > 0) {
                cart.addItem(newItem);
            } else if (quantity == 0){
                cart.removeItem(newItem);
            }
            session.setAttribute("cart", cart);
            url = "/cartPages/yourCart.jsp";
        } else if (action.equals("checkOut")) {
            url = "/cartPages/checkOut.jsp";
        } else if (action.equals("back")) {
            HttpSession session = request.getSession();
            session.removeAttribute("cart");
            url = "/cartPages/index.jsp";
        }

        sc.getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
