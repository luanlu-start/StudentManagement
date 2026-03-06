/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.DepartmentDAO;
import dao.LecturerDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import model.Department;
import model.Lecturer;

/**
 *
 * @author Legion
 */
@WebServlet(name = "LecturerController", urlPatterns = {"/lecturer"})
public class LecturerController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet LecturerController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet LecturerController at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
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
        String action = request.getParameter("action");
        LecturerDAO dao = new LecturerDAO();
        DepartmentDAO departmentDAO = new DepartmentDAO();
        if (action == null) {
            action = "all";
        }

        switch (action) {
            case "all":
                List<Lecturer> list = dao.getAllLecturer();
                request.setAttribute("listLecturer", list);
                request.setAttribute("home_view", "lecturer.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "delete":
                int id = Integer.parseInt(request.getParameter("id"));
                Lecturer lecturer = dao.getLecturerById(id);
                request.setAttribute("lecturer", lecturer);
                request.setAttribute("home_view", "deleteLecturer.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "edit":
                int uId = Integer.parseInt(request.getParameter("id"));
                Lecturer ulecturer = dao.getLecturerById(uId);
                List<Department> departmentList = departmentDAO.getAllDepartments();

                request.setAttribute("departmentList", departmentList);
                request.setAttribute("lecturer", ulecturer);
                request.setAttribute("home_view", "editLecturer.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "view":
                int vId = Integer.parseInt(request.getParameter("id"));
                Lecturer vlecturer = dao.getLecturerById(vId);
                request.setAttribute("lecturer", vlecturer);
                request.setAttribute("home_view", "viewLecturer.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "add":
                List<Department> depList = departmentDAO.getAllDepartments();
                request.setAttribute("departmentList", depList);
                request.setAttribute("home_view", "createLecturer.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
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
        LecturerDAO dao = new LecturerDAO();
        DepartmentDAO departmentDAO = new DepartmentDAO();
        if (action == null) {
            action = "all";
        }

        switch (action) {
            case "delete":
                int id = Integer.parseInt(request.getParameter("lecturerId"));
                Boolean deleteSuccess = dao.deleteLecturerById(id);
                HttpSession session = request.getSession();
                if (deleteSuccess) {
                    session.setAttribute("message", "Lecturer deleted successfully!");
                    session.setAttribute("messageType", "success");
                } else {
                    session.setAttribute("message", "Failed to delete lecturer!");
                    session.setAttribute("messageType", "error");
                }
                response.sendRedirect("lecturer");
                break;
            case "edit":
                int lecId = Integer.parseInt(request.getParameter("lecturerID"));
                String lecName = request.getParameter("lecturerName");
                String email = request.getParameter("email");

                Department dep = departmentDAO.getDepartmentByCode(request.getParameter("depCode"));

                String title = request.getParameter("title");
                String phone = request.getParameter("phone");

                Lecturer eLecturer = new Lecturer(lecId, lecName, email, phone, title, dep);
                Boolean updateSuccess = dao.updateLecturerById(eLecturer);
                HttpSession usession = request.getSession();
                if (updateSuccess) {
                    usession.setAttribute("message", "Lecturer update successfully!");
                    usession.setAttribute("messageType", "success");
                } else {
                    usession.setAttribute("message", "Failed to update lecturer!");
                    usession.setAttribute("messageType", "error");
                }
                response.sendRedirect("lecturer");
                break;
            case "add":
                String name = request.getParameter("lecturerName");
                String mail = request.getParameter("email");

                Department aDep = departmentDAO.getDepartmentByCode(request.getParameter("department"));

                String lTitle = request.getParameter("title");
                String lPhone = request.getParameter("phone");

                Lecturer aLecturer = new Lecturer(name, mail, lPhone, lTitle, aDep);
                Boolean addSuccess = dao.addNewLecturer(aLecturer);
                HttpSession asession = request.getSession();
                if (addSuccess) {
                    asession.setAttribute("message", "Lecturer added successfully!");
                    asession.setAttribute("messageType", "success");
                } else {
                    asession.setAttribute("message", "Failed to add new lecturer!");
                    asession.setAttribute("messageType", "error");
                }
                response.sendRedirect("lecturer");
                break;

        }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
