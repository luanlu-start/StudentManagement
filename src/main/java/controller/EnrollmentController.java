/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.util.List;

import dao.AssessmentDAO;
import dao.ClassDAO;
import dao.CourseDAO;
import dao.DepartmentDAO;
import dao.EnrollmentDAO;
import dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Assessment;
import model.Classes;
import model.Course;
import model.Department;
import model.Student;

/**
 *
 * @author Le Nhut Huy - CE200376<huylnce200376fpt@gmail.com>
 */
@WebServlet(name = "EnrollmentController", urlPatterns = {"/enrollment"})
public class EnrollmentController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        DepartmentDAO depDAO = new DepartmentDAO();
        StudentDAO stuDAO = new StudentDAO();
        ClassDAO claDAO = new ClassDAO();
        AssessmentDAO assessDAO = new AssessmentDAO();
        CourseDAO courseDAO = new CourseDAO();
        String action = request.getParameter("action");
        if (action == null) {
            action = "all";
        }
        switch (action) {
            case "all":
                List<Assessment> assessList = assessDAO.getAllAssessment();
                int totalAssessment = assessList.size();

                List<Department> departmentList = depDAO.getAllDepartments();
                int totalDepartment = departmentList.size();

                List<Student> Studentlist = stuDAO.getAllStudent();
                int totalStudent = Studentlist.size();

                List<Course> CourseList = courseDAO.getALlCouse();
                int totalCourse = CourseList.size();

                request.setAttribute("totalCourse", totalCourse);
                request.setAttribute("totalAssessment", totalAssessment);
                request.setAttribute("totalDepartment", totalDepartment);
                request.setAttribute("totalStudent", totalStudent);

                request.setAttribute("listAssessment", assessList);
                request.setAttribute("departmentList", departmentList);

                break;
            case "addStudent":
                String classIdParam = request.getParameter("classId");
                List<Student> allStudent = stuDAO.getAllStudent();
                List<Classes> allClasses = claDAO.getAllClass();

                request.setAttribute("allStudent", allStudent);
                request.setAttribute("allClass", allClasses);

                // Nếu có classId từ URL thì chọn sẵn
                if (classIdParam != null && !classIdParam.isEmpty()) {
                    try {
                        int preSelectedClassId = Integer.parseInt(classIdParam);
                        request.setAttribute("preSelectedClassId", preSelectedClassId);
                    } catch (NumberFormatException e) {
                        // Ignore invalid classId
                    }
                }

                request.setAttribute("home_view", "createEnrollment.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;  
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        DepartmentDAO depDAO = new DepartmentDAO();
        EnrollmentDAO enrollDAO = new EnrollmentDAO();
        StudentDAO stuDAO = new StudentDAO();
        ClassDAO claDAO = new ClassDAO();
        AssessmentDAO assessDAO = new AssessmentDAO();
        CourseDAO courseDAO = new CourseDAO();
        String action = request.getParameter("action");
        if (action == null) {
            action = "all";
        }
        switch (action) {
            case "all":
                List<Assessment> assessList = assessDAO.getAllAssessment();
                int totalAssessment = assessList.size();

                List<Department> departmentList = depDAO.getAllDepartments();
                int totalDepartment = departmentList.size();

                List<Student> Studentlist = stuDAO.getAllStudent();
                int totalStudent = Studentlist.size();

                List<Course> CourseList = courseDAO.getALlCouse();
                int totalCourse = CourseList.size();

                request.setAttribute("totalCourse", totalCourse);
                request.setAttribute("totalAssessment", totalAssessment);
                request.setAttribute("totalDepartment", totalDepartment);
                request.setAttribute("totalStudent", totalStudent);

                request.setAttribute("listAssessment", assessList);
                request.setAttribute("departmentList", departmentList);
                request.setAttribute("home_view", "enrollment.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "addStudent":
                int studentId;
                int classId;
                try {
                    studentId = Integer.parseInt(request.getParameter("studentId"));
                    classId = Integer.parseInt(request.getParameter("classId"));
                    enrollDAO.createEnrollment(studentId, classId);
                    List<Classes> allClass = claDAO.getAllClass();
                    request.setAttribute("listClasses", allClass);
                    request.setAttribute("home_view", "class.jsp");
                    request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                } catch (Exception e) {
                    List<Classes> allClass = claDAO.getAllClass();
                    request.setAttribute("listClasses", allClass);
                    request.setAttribute("home_view", "class.jsp");
                    request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                }
                break;
            case "deleteStudent":
                int studentIdDel = Integer.parseInt(request.getParameter("studentId"));
                int classIdDel = Integer.parseInt(request.getParameter("classId"));
                Student student = stuDAO.getStudentById(studentIdDel);
                Classes classes = claDAO.getClassById(classIdDel);
                request.setAttribute("classes", classes);
                request.setAttribute("student", student);
                request.setAttribute("home_view", "deleteEnrollment.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "confirmDeleteStudent":
                int studentIdConfirm = Integer.parseInt(request.getParameter("studentId"));
                int classIdConfirm = Integer.parseInt(request.getParameter("classId"));
                enrollDAO.deleteEnrollment(studentIdConfirm, classIdConfirm);
                // CHỖ NÀY A lUÂN ĐÀNH PHẢI TỰ CHỈNH TẠI E KO BIẾT SERVLET CLASSES CỦA A ĐƯỢC VIẾT NHƯ NÀO
                List<Classes> allClasses = claDAO.getAllClass();
                request.setAttribute("listClasses", allClasses);
                request.setAttribute("home_view", "class.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
        }

    }
}
