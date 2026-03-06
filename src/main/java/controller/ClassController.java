/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.ClassDAO;
import dao.CourseDAO;
import dao.LecturerDAO;
import dao.SemesterDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import model.Classes;
import model.Course;
import model.Lecturer;
import model.Semester;
import model.Student;

/**
 *
 * @author Legion
 */
@WebServlet(name = "ClassController", urlPatterns = {"/classes"})
public class ClassController extends HttpServlet {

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
            out.println("<title>Servlet ClassController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ClassController at " + request.getContextPath() + "</h1>");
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
        ClassDAO classDAO = new ClassDAO();
        CourseDAO courseDAO = new CourseDAO();
        LecturerDAO lecturerDAO = new LecturerDAO();
        SemesterDAO semesterDAO = new SemesterDAO();


        if (action == null) {
            action = "all";
        }

        switch (action) {

            case "all":
                List<Classes> classList = classDAO.getAllClass();
                List<Course> courseList = courseDAO.getALlCouse();
                List<Lecturer> lecturerList = lecturerDAO.getAllLecturer();
                List<Semester> semesterList = semesterDAO.getAllSemester();
                int totalClasses = classList.size();
                int totalSemesters = semesterList.size();
                request.setAttribute("totalClasses", totalClasses);
                request.setAttribute("totalSemesters", totalSemesters);
                request.setAttribute("listClasses", classList);
                request.setAttribute("listCourses", courseList);
                request.setAttribute("listLecturers", lecturerList);
                request.setAttribute("listSemesters", semesterList);
                request.setAttribute("home_view", "class.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
                
            case "view":
                try {
                    int classId = Integer.parseInt(request.getParameter("id"));
                    List<Student> stdList = classDAO.getStudentsByClassId(classId);
                    Classes viewClass = classDAO.getClassById(classId);
                    request.setAttribute("classInfo", viewClass);
                    request.setAttribute("studentList", stdList);
                    request.setAttribute("home_view", "viewClass.jsp");
                    request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                } catch (NumberFormatException e) {
                    response.sendRedirect("classes?action=all");
                }
                break;

            case "delete":
                try {
                    int classId = Integer.parseInt(request.getParameter("id"));
                    Classes deleteClass = classDAO.getClassById(classId);
                    if (deleteClass != null) {
                        request.setAttribute("classInfo", deleteClass);
                        request.setAttribute("home_view", "deleteClass.jsp");
                        request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                    } else {
                        response.sendRedirect("classes?action=all");
                    }
                } catch (NumberFormatException e) {
                    response.sendRedirect("classes?action=all");
                }
                break;
                
            case "edit":
                try {
                    int classId = Integer.parseInt(request.getParameter("id"));
                    Classes editClass = classDAO.getClassById(classId);
                    if (editClass != null) {
                        List<Lecturer> electurerList = lecturerDAO.getAllLecturer();
                        List<Semester> esemesterList = semesterDAO.getAllSemester();
                        request.setAttribute("classInfo", editClass);
                        request.setAttribute("lecturerList", electurerList);
                        request.setAttribute("semesterList", esemesterList);
                        request.setAttribute("home_view", "editClass.jsp");
                        request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                    } else {
                        response.sendRedirect("classes?action=all");
                    }
                } catch (NumberFormatException e) {
                    response.sendRedirect("classes?action=all");
                }
                break;

            case "add":
                try {
                    List<Course> acourseList = courseDAO.getALlCouse();
                    List<Lecturer> alecturerList = lecturerDAO.getAllLecturer();
                    List<Semester> asemesterList = semesterDAO.getAllSemester();
                    
                    request.setAttribute("listCourses", acourseList);
                    request.setAttribute("listLecturers", alecturerList);
                    request.setAttribute("listSemesters", asemesterList);
                 
                    request.setAttribute("home_view", "createClass.jsp");
                    request.getRequestDispatcher("dashboard.jsp").forward(request, response);

                } catch (Exception e) {                 
                    e.printStackTrace();
                    response.sendRedirect("home");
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
        ClassDAO classDAO = new ClassDAO();
        HttpSession session = request.getSession();

        if (action == null) {
            action = "all";
        }

        switch (action) {
            case "delete":
                try {
                    int classId = Integer.parseInt(request.getParameter("classId"));
                    boolean deleteSuccess = classDAO.deleteClassById(classId);

                    if (deleteSuccess) {
                        session.setAttribute("message", "Class deleted successfully!");
                        session.setAttribute("messageType", "success");
                    } else {
                        session.setAttribute("message", "Failed to delete class!");
                        session.setAttribute("messageType", "error");
                    }
                } catch (NumberFormatException e) {
                    session.setAttribute("message", "Invalid class ID!");
                    session.setAttribute("messageType", "error");
                }

                response.sendRedirect("classes?action=all");
                break;

            case "edit":
                try {
                    int classId = Integer.parseInt(request.getParameter("classId"));
                    int semesterId = Integer.parseInt(request.getParameter("semesterId"));
                    int lecturerId = Integer.parseInt(request.getParameter("lecturerId"));
                    String room = request.getParameter("room");
                    String schedule = request.getParameter("schedule");
                  
                    boolean updateSuccess = classDAO.updateClass(classId, lecturerId, semesterId, room, schedule);

                    if (updateSuccess) {
                        session.setAttribute("message", "Class updated successfully!");
                        session.setAttribute("messageType", "success");
                    } else {
                        session.setAttribute("message", "Failed to update class.");
                        session.setAttribute("messageType", "error");
                    }
                } catch (NumberFormatException e) {
                    session.setAttribute("message", "Invalid data provided. Update failed.");
                    session.setAttribute("messageType", "error");
                    e.printStackTrace();
                }
          
                response.sendRedirect("classes?action=all");
                break;
            case "add":
                try {                
                    String code = request.getParameter("code");
                    int courseId = Integer.parseInt(request.getParameter("courseId"));
                    int lecturerId = Integer.parseInt(request.getParameter("lecturerId"));
                    int semesterId = Integer.parseInt(request.getParameter("semesterId"));
                    String room = request.getParameter("room");
                    String schedule = request.getParameter("schedule");
                 
                    boolean success = classDAO.addNewClass(code, courseId, lecturerId, semesterId, room, schedule);

                    if (success) {
                        session.setAttribute("message", "New class '" + code + "' created successfully!");
                        session.setAttribute("messageType", "success");
                    } else {
                        session.setAttribute("message", "Failed to create class. (Class code might already exist).");
                        session.setAttribute("messageType", "error");
                    }
                } catch (Exception e) {
                    session.setAttribute("message", "Error creating class: " + e.getMessage());
                    session.setAttribute("messageType", "error");
                    e.printStackTrace();
                }
               
                response.sendRedirect("classes?action=all");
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
