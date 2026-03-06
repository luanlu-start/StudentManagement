/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.CourseDAO;
import dao.DepartmentDAO;
import dao.EnrollmentDAO;
import dao.StudentDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import model.Course;
import model.Department;
import model.Enrollment;
import model.Student;

/**
 *
 * @author Legion
 */
@WebServlet(name = "CourseController", urlPatterns = {"/course"})
public class CourseController extends HttpServlet {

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
            out.println("<title>Servlet CourseController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CourseController at " + request.getContextPath() + "</h1>");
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
        CourseDAO courseDAO = new CourseDAO();
        StudentDAO stuDAO = new StudentDAO();
        EnrollmentDAO enrDAO = new EnrollmentDAO();

        String action = request.getParameter("action");
        if (action == null) {
            action = "all";
        }

        switch (action) {
            case "all":
                List<Course> listCourse = courseDAO.getALlCouse();
                int totalCourse = listCourse.size();

                List<Student> Studentlist = stuDAO.getAllStudent();
                int totalStudent = Studentlist.size();

                List<Enrollment> enrollList = enrDAO.getAllEnrollment();
                int totalEnroll = enrollList.size();

                request.setAttribute("totalCourses", totalCourse);
                request.setAttribute("totalStudents", totalStudent);
                request.setAttribute("totalEnrolls", totalEnroll);
                request.setAttribute("listCourse", listCourse);
                request.setAttribute("home_view", "course.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "add":
                // hiển thị form thêm mới
                request.setAttribute("home_view", "createCourse.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "update":
                // hiển thị form sửa
                int id = Integer.parseInt(request.getParameter("id"));
                Course c = courseDAO.getCourseById(id);
                request.setAttribute("course", c);
                request.setAttribute("home_view", "editCourse.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "delete":
                // hiển thị trang xác nhận xóa
                int delId = Integer.parseInt(request.getParameter("id"));
                Course delCourse = courseDAO.getCourseById(delId);
                request.setAttribute("course", delCourse);
                request.setAttribute("home_view", "deleteCourse.jsp");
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
        CourseDAO courseDAO = new CourseDAO();
        String action = request.getParameter("action");

        switch (action) {
            case "add":
                String code = request.getParameter("code");
                String title = request.getParameter("title");
                int credits = Integer.parseInt(request.getParameter("credits"));
                String deptCode = request.getParameter("departmentCode");

                Department d = new Department();
                d.setCode(deptCode);
                Course newCourse = new Course(0, code, title, credits, d);

                courseDAO.insertCourse(newCourse);
                response.sendRedirect("course");
                break;
            case "update":
                int id = Integer.parseInt(request.getParameter("id"));
                String ucode = request.getParameter("code");
                String utitle = request.getParameter("title");
                int ucredits = Integer.parseInt(request.getParameter("credits"));
                String udept = request.getParameter("departmentCode");

                Department ud = new Department();
                ud.setCode(udept);
                Course updated = new Course(id, ucode, utitle, ucredits, ud);

                courseDAO.updateCourse(updated);
                response.sendRedirect("course");
                break;

            case "delete":
                int did = Integer.parseInt(request.getParameter("id"));
                courseDAO.deleteCourse(did);
                response.sendRedirect("course");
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
