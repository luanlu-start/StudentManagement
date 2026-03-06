/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.DepartmentDAO;
import dao.StudentDAO;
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
import model.Student;

/**
 *
 * @author Legion
 */
@WebServlet(name = "DepartmentController", urlPatterns = {"/department"})
public class DepartmentController extends HttpServlet {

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
            out.println("<title>Servlet DepartmentController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet DepartmentController at " + request.getContextPath() + "</h1>");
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

        DepartmentDAO depDAO = new DepartmentDAO();
        StudentDAO stuDAO = new StudentDAO();

        String action = request.getParameter("action");
        if (action == null) {
            action = "all";
        }

        switch (action) {
            case "all":
                List<Department> departmentList = depDAO.getAllDepartments();
                int totalDepartment = departmentList.size();

                List<Student> Studentlist = stuDAO.getAllStudent();
                int totalStudent = Studentlist.size();

                request.setAttribute("totalDepartment", totalDepartment);
                request.setAttribute("totalStudent", totalStudent);
                request.setAttribute("departmentList", departmentList);
                request.setAttribute("home_view", "department.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "edit":
                String depCode = request.getParameter("depCode");
                Department editDepartment = depDAO.getDepartmentByCode(depCode);
                request.setAttribute("editDepartment", editDepartment);
                request.setAttribute("home_view", "editDepartment.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "delete":
                String delCode = request.getParameter("depCode");
                Department delDepartment = depDAO.getDepartmentByCode(delCode);
                request.setAttribute("department", delDepartment);
                request.setAttribute("home_view", "deleteDepartment.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "add":
                request.setAttribute("home_view", "createDepartment.jsp");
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
        DepartmentDAO depDAO = new DepartmentDAO();
        StudentDAO stuDAO = new StudentDAO();

        String action = request.getParameter("action");
        if (action == null) {
            action = "all";
        }

        switch (action) {
            case "edit":
                String depName = request.getParameter("departmentName");
                String depHead = request.getParameter("departmentHead");
                String email = request.getParameter("email");
                String phone = request.getParameter("phone");
                String code = request.getParameter("departmentCode");

                boolean update = depDAO.updateDepartmentByCode(depName, depHead, email, phone, code);
                if (update) {
                    response.sendRedirect("department");
                } else {
                    request.setAttribute("ErrorMsg", "Fail to update department!");
                    Department editDepartment = depDAO.getDepartmentByCode(code);
                    request.setAttribute("editDepartment", editDepartment);
                    request.setAttribute("home_view", "department.jsp");
                    request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                }
                break;

            case "delete":
                String dCode = request.getParameter("depCode");

                boolean deleteSuccess = depDAO.deleteDepartmentByCode(dCode);

                HttpSession dsession = request.getSession();
                if (deleteSuccess) {
                    dsession.setAttribute("message", "Department deleted successfully!");
                    dsession.setAttribute("messageType", "success");
                } else {
                    dsession.setAttribute("message", "Failed to delete department!");
                    dsession.setAttribute("messageType", "error");
                }
                response.sendRedirect("department");
                break;
            case "add":
                String departmentCode = request.getParameter("departmentCode");
                String aDepartmentName = request.getParameter("departmentName");
                String aDepartmentHead = request.getParameter("departmentHead");
                String aEmail = request.getParameter("email");
                String aPhone = request.getParameter("phone");

                Department aDepartment = new Department(departmentCode, aDepartmentName, aDepartmentHead, aPhone, aEmail);
                boolean addSuccess = depDAO.addNewDepartment(aDepartment);
                HttpSession asession = request.getSession();
                if (addSuccess) {
                    asession.setAttribute("message", "Department add successfully!");
                    asession.setAttribute("messageType", "success");
                } else {
                    asession.setAttribute("message", "Failed to add department!");
                    asession.setAttribute("messageType", "error");
                }
                response.sendRedirect("department");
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
