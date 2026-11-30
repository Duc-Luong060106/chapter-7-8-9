package com.murach.email.email;

import java.io.*;
import java.util.ArrayList;
import java.util.Date;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

import com.murach.email.business.User;
//import com.murach.data.UserDB;
import com.murach.email.data.UserIO;

public class EmailListServlet extends HttpServlet
{    
    @Override
    protected void doPost(HttpServletRequest request, 
                          HttpServletResponse response) 
                          throws ServletException, IOException {

        HttpSession session = request.getSession();

        String action = request.getParameter("action");
        if (action == null) {
            action = "join";
        }

        String url = "/emailPages/index.jsp";
        if (action.equals("join")) {
            url = "/emailPages/index.jsp";
        }
        else if (action.equals("add")) {
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");

            User user = new User(firstName, lastName, email);
//            UserDB.insert(user);

            session.setAttribute("user", user);
            url = "/emailPages/thanks.jsp";
        }

        Date currentDate = new Date();
        request.setAttribute("currentDate", currentDate);

        String path = getServletContext().getRealPath("/WEB-INF/EmailList.txt");
        ArrayList<User> users = UserIO.getUsers(path);
        session.setAttribute("users", users);

        getServletContext()
            .getRequestDispatcher(url)
            .forward(request, response);
    }    
    
    @Override
    protected void doGet(HttpServletRequest request, 
                          HttpServletResponse response) 
                          throws ServletException, IOException {
        doPost(request, response);
    }    
}