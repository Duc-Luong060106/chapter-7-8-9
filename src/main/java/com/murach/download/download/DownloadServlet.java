package com.murach.download.download;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

import com.murach.download.business.Product;
import com.murach.download.business.User;
import com.murach.download.data.ProductIO;
import com.murach.download.data.UserIO;
import com.murach.download.util.CookieUtil;

public class DownloadServlet extends HttpServlet {

    @Override
    public void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException, ServletException {

        String action = request.getParameter("action");
        if (action == null) {
            action = "viewAlbums";
        }

        String url = "/downloadPages/index.jsp";
        if (action.equals("viewAlbums")) {
            url = "/downloadPages/index.jsp";
        } else if (action.equals("checkUser")) {
            url = checkUser(request, response);
        } else if (action.equals("viewCookies")) {
            url = "/downloadPages/view_cookies.jsp";
        } else if (action.equals("deleteCookies")) {
            url = deleteCookies(request, response);
        }

        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    @Override
    public void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException, ServletException {

        String action = request.getParameter("action");

        String url = "/downloadPages/index.jsp";
        if (action.equals("registerUser")) {
            url = registerUser(request, response);
        }

        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    private String checkUser(HttpServletRequest request,
            HttpServletResponse response) {

        String productCode = request.getParameter("productCode");
        HttpSession session = request.getSession();

        ServletContext sc = this.getServletContext();
        String productPath = sc.getRealPath("/WEB-INF/products.txt");
        Product product = ProductIO.getProduct(productCode, productPath);
        session.setAttribute("product", product);

        session.setAttribute("productCode", productCode);

        User user = (User) session.getAttribute("user");

        String url;
        if (user == null) {
            Cookie[] cookies = request.getCookies();
            String emailAddress =
                CookieUtil.getCookieValue(cookies, "userEmail");
            if (emailAddress == null || emailAddress.equals("")) {
                emailAddress =
                    CookieUtil.getCookieValue(cookies, "emailCookie");
            }

            // if cookie doesn't exist, go to Registration page
            if (emailAddress == null || emailAddress.equals("")) {
                url = "/downloadPages/register.jsp";
            }
            else {
                String path = sc.getRealPath("/WEB-INF/EmailList.txt");
                user = UserIO.getUser(emailAddress, path);
                session.setAttribute("user", user);
                url = "/downloadPages/" + productCode + "_download.jsp";
            }
        }
        else {
            url = "/downloadPages/" + productCode + "_download.jsp";
        }
        return url;
    }

    private String registerUser(HttpServletRequest request,
            HttpServletResponse response) {

        String email = request.getParameter("email");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");

        User user = new User();
        user.setEmail(email);
        user.setFirstName(firstName);
        user.setLastName(lastName);

        ServletContext sc = getServletContext();
        String path = sc.getRealPath("/WEB-INF/EmailList.txt");
        UserIO.add(user, path);

        HttpSession session = request.getSession();
        session.setAttribute("user", user);

        Cookie c1 = new Cookie("userEmail", email);
        c1.setMaxAge(60 * 60 * 24 * 365 * 3);
        c1.setPath("/");
        response.addCookie(c1);

        // add a cookie that stores the user's first name as a cookie (Ex 9-1)
        Cookie c2 = new Cookie("firstNameCookie", firstName);
        c2.setMaxAge(60 * 60 * 24 * 365 * 3);
        c2.setPath("/");
        response.addCookie(c2);

        Product product = (Product) session.getAttribute("product");
        String url = "/downloadPages/" + product.getCode() + "_download.jsp";
        return url;
   }

    private String deleteCookies(HttpServletRequest request,
            HttpServletResponse response) {

        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                cookie.setMaxAge(0);
                cookie.setPath("/");
                response.addCookie(cookie);
            }
        }
        String url = "/downloadPages/delete_cookies.jsp";
        return url;
    }
}
