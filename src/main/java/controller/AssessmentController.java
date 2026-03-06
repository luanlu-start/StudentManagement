/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.util.List;

import dao.AssessmentDAO;
import dao.CourseDAO;
import dao.DepartmentDAO;
import dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Assessment;
import model.Course;
import model.Department;
import model.Student;

/**
 *
 * @author Legion
 */
@WebServlet(name = "AssessmentController", urlPatterns = {"/assessment"})
public class AssessmentController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        DepartmentDAO depDAO = new DepartmentDAO();
        StudentDAO stuDAO = new StudentDAO();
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
                request.setAttribute("allCourse", CourseList); // THÊM DÒNG NÀY
                request.setAttribute("home_view", "assessment.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "create":
                String courseIdParam = request.getParameter("courseId");
                List<Course> allCourse = courseDAO.getALlCouse();
                request.setAttribute("allCourse", allCourse);
                
                // Nếu có courseId từ URL thì chọn sẵn
                if (courseIdParam != null && !courseIdParam.isEmpty()) {
                    try {
                        int preSelectedId = Integer.parseInt(courseIdParam);
                        request.setAttribute("preSelectedCourseId", preSelectedId);
                    } catch (NumberFormatException e) {
                        // Ignore invalid courseId
                    }
                }
                
                request.setAttribute("home_view", "createAssessment.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "edit":
                int id = Integer.parseInt(request.getParameter("id"));
                List<Course> allCourse4Edit = courseDAO.getALlCouse();
                request.setAttribute("allCourse", allCourse4Edit);
                Assessment assessment = assessDAO.getAssessmentById(id);
                request.setAttribute("assessment", assessment);
                request.setAttribute("home_view", "editAssessment.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "delete":
                int idDelete = Integer.parseInt(request.getParameter("id"));
                List<Course> allCourse4Delete = courseDAO.getALlCouse();
                request.setAttribute("allCourse", allCourse4Delete);
                Assessment assessmentDelete = assessDAO.getAssessmentById(idDelete);
                request.setAttribute("assessment", assessmentDelete);
                request.setAttribute("home_view", "deleteAssessment.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
    DepartmentDAO depDAO = new DepartmentDAO();
    StudentDAO stuDAO = new StudentDAO();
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
            request.setAttribute("allCourse", CourseList);
            request.setAttribute("home_view", "assessment.jsp");
            request.getRequestDispatcher("dashboard.jsp").forward(request, response);
            break;
        case "create":
            String type = request.getParameter("type");
            double weight = Double.parseDouble(request.getParameter("weight"));
            int courseId = Integer.parseInt(request.getParameter("courseId"));
            assessDAO.createAssessment(type, weight, courseId);
            
            response.sendRedirect("assessment?action=all");
            return;
        case "edit":
            int id = Integer.parseInt(request.getParameter("id"));
            String typeE = request.getParameter("type");
            double weightE = Double.parseDouble(request.getParameter("weight"));
            int courseIdE = Integer.parseInt(request.getParameter("courseId"));
            assessDAO.updateAssessment(typeE, weightE, courseIdE, id);
            
            response.sendRedirect("assessment?action=all");
            return;
        case "delete":
            int idDelete = Integer.parseInt(request.getParameter("id"));
            assessDAO.deleteAssessmentById(idDelete);
            
            response.sendRedirect("assessment?action=all");
            return;
    }
}
}
