/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.LecturerDAO;
import dao.UserDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import model.Lecturer;
import model.User;

/**
 *
 * @author Legion
 */
@WebServlet(name = "UserController", urlPatterns = {"/user"})
public class UserController extends HttpServlet {

    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User loginUser = (User) request.getSession().getAttribute("user");
        String action = request.getParameter("action");
        UserDAO dao = new UserDAO();

        if (action == null) {
            action = "all";
        }

        if (!action.equals("all")) {
            if (loginUser == null || !loginUser.getRole().equals("admin")) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "You do not have permission.");
                return;
            }
        }

        switch (action) {
            case "all":
                List<User> list = dao.getAllUser();
                request.setAttribute("listUser", list);
                request.setAttribute("home_view", "user.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;

            case "add":

                LecturerDAO lecturerDAO = new LecturerDAO();
                List<Lecturer> lecturerList = lecturerDAO.getAllLecturer();
                request.setAttribute("listLecturers", lecturerList);

                request.setAttribute("home_view", "createUser.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "delete":
                try {
                    int id = Integer.parseInt(request.getParameter("id"));

                    if (loginUser.getId() == id) {
                        HttpSession session = request.getSession();
                        session.setAttribute("message", "You cannot delete your own account!");
                        session.setAttribute("messageType", "error");
                        response.sendRedirect("user");
                        return;
                    }

                    User userToDelete = dao.getUserById(id);
                    if (userToDelete != null) {
                        request.setAttribute("userToDelete", userToDelete);
                        request.setAttribute("home_view", "deleteUser.jsp");
                        request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                    } else {
                        response.sendRedirect("user");
                    }
                } catch (Exception e) {
                    response.sendRedirect("user");
                }
                break;

        }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        HttpSession session = request.getSession();
        User loginUser = (User) session.getAttribute("user");

        if (loginUser == null || !loginUser.getRole().equals("admin")) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "You do not have permission.");
            return;
        }

        if (action == null) {
            response.sendRedirect("user");
            return;
        }
        switch (action) {
            case "add":
                try {
                    String username = request.getParameter("username");
                    String pass = request.getParameter("password");
                    String role = request.getParameter("role");

                    int lecturerId = 0;
                    String lecId = request.getParameter("lecturerId");
                    if (lecId != null && !lecId.isEmpty()) {
                        lecturerId = Integer.parseInt(lecId);
                    }

                    UserDAO userDAO = new UserDAO();
                    Lecturer lecturer = null;

                    if (role.equals("teacher") && lecturerId > 0) {
                        LecturerDAO lecturerDAO = new LecturerDAO();
                        lecturer = lecturerDAO.getLecturerById(lecturerId);
                    }

                    User newUser = new User(username, pass, role, lecturer);

                    boolean success = userDAO.addNewUser(newUser);

                    if (success) {
                        session.setAttribute("message", "User '" + username + "' created successfully!");
                        session.setAttribute("messageType", "success");
                    } else {
                        session.setAttribute("message", "Failed to create user. Username might already exist.");
                        session.setAttribute("messageType", "error");
                    }
                } catch (Exception e) {
                    session.setAttribute("message", "Error creating user: " + e.getMessage());
                    session.setAttribute("messageType", "error");
                }

                response.sendRedirect("user");
                break;

            case "delete":
                try {
                    int id = Integer.parseInt(request.getParameter("userId"));

                    if (loginUser.getId() == id) {
                        session.setAttribute("message", "You cannot delete your own account!");
                        session.setAttribute("messageType", "error");
                    } else {
                        UserDAO dao = new UserDAO();
                        boolean success = dao.deleteUserById(id);

                        if (success) {
                            session.setAttribute("message", "User deleted successfully!");
                            session.setAttribute("messageType", "success");
                        } else {
                            session.setAttribute("message", "Failed to delete user.");
                            session.setAttribute("messageType", "error");
                        }
                    }
                } catch (Exception e) {
                    session.setAttribute("message", "Error deleting user: " + e.getMessage());
                    session.setAttribute("messageType", "error");
                }
                response.sendRedirect("user");
                break;

        }
    }
}
