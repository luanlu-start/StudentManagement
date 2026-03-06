/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.CourseDAO;
import dao.DepartmentDAO;
import dao.EnrollmentDAO;
import dao.LecturerDAO;
import dao.SemesterDAO;
import dao.StudentDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import model.Course;
import model.Department;
import model.Enrollment;
import model.Lecturer;
import model.Semester;
import model.Student;

/**
 *
 * @author Legion
 */
@WebServlet(name = "HomeController", urlPatterns = {"/home"})
public class HomeController extends HttpServlet {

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
        LecturerDAO lecturerDAO = new LecturerDAO();
        SemesterDAO sememsterDAO = new SemesterDAO();
        DepartmentDAO departmentDAO = new DepartmentDAO();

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
                
                List<Lecturer> lecturerList = lecturerDAO.getAllLecturer();
                int totalLecturer = lecturerList.size();
                
                List<Department> departmentList = departmentDAO.getAllDepartments();
                int totalDepartment = departmentList.size();
                
                List<Semester> semesterList = sememsterDAO.getAllSemester();

                request.setAttribute("totalDepartment", totalDepartment);
                request.setAttribute("totalLecturers", totalLecturer);
                request.setAttribute("totalCourses", totalCourse);
                request.setAttribute("totalStudents", totalStudent);
                request.setAttribute("totalEnrolls", totalEnroll);
                
                request.setAttribute("lecturerList", lecturerList);
                request.setAttribute("listCourse", listCourse);
                request.setAttribute("Studentlist", Studentlist);
                request.setAttribute("semesterList", semesterList);
                request.setAttribute("home_view", "home.jsp");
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
        
    }
}
