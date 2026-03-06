/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.ClassDAO;
import dao.DepartmentDAO;
import dao.EnrollmentDAO;
import dao.StudentDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.sql.Date;
import java.util.List;
import model.Classes;
import model.Course;
import model.Department;
import model.Student;

/**
 *
 * @author Legion
 */
@WebServlet(name = "StudentController", urlPatterns = {"/student"})
public class StudentController extends HttpServlet {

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
        EnrollmentDAO enrollDAO = new EnrollmentDAO();
        ClassDAO classDAO = new ClassDAO();
        DepartmentDAO depDAO = new DepartmentDAO();
        StudentDAO dao = new StudentDAO();
        int pagSize = 8;
        String i = request.getParameter("i");
        int pagIndex = 1;

        if (action == null) {
            action = "all";
        }
        if (i != null) {
            pagIndex = Integer.parseInt(i);
        }
        request.setAttribute("filter", false); // Dùng để phân trang biết đang filter

        switch (action) {
            case "all":
                List<Student> list = dao.getAllStudent();
                List<Student> listPag = pagnigation(list, pagIndex, pagSize);
                request.setAttribute("listStd", listPag);
                int totalPage = (list.size() + pagSize - 1) / pagSize;
                request.setAttribute("page", pagIndex);
                request.setAttribute("totalPage", totalPage);
                request.setAttribute("listDepartmet", depDAO.getAllDepartments());
                request.setAttribute("home_view", "student.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "edit":
                int id = Integer.parseInt(request.getParameter("id"));
                Student student = dao.getStudentById(id);

                List<Department> departmentList = depDAO.getAllDepartments();
                request.setAttribute("departmentList", departmentList);
                request.setAttribute("student", student);
                request.setAttribute("home_view", "editStudent.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "delete":
                int dId = Integer.parseInt(request.getParameter("id"));
                Student dstudent = dao.getStudentById(dId);
                request.setAttribute("student", dstudent);
                request.setAttribute("home_view", "deleteStudent.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "add":
                List<Department> depList = depDAO.getAllDepartments();
                request.setAttribute("depList", depList);
                request.setAttribute("home_view", "createStudent.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "view":
                int vId = Integer.parseInt(request.getParameter("id"));
                Student vStudent = dao.getStudentById(vId);

//                List<Classes> classList = classDAO.getEnrolledClassesByStudentId(vId);
//                List<Course> courseList = enrollDAO.getEnrolledCourseByStudentID(vId);
//                
//                request.setAttribute("classList", classList);
//                request.setAttribute("enrolledCourses", courseList);
                request.setAttribute("student", vStudent);
                request.setAttribute("home_view", "viewStudent.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "fillter":
                request.setAttribute("filter", true); // Dùng để phân trang biết đang filter
                request.setAttribute("listDepartmet", depDAO.getAllDepartments());

                String studentName = request.getParameter("nameStudent");
                String departmentName = request.getParameter("departmentname");

                if (studentName == null || studentName.trim().isEmpty()) {
                    studentName = ""; // nếu null hoặc rỗng thì coi như không filter tên
                }
                if (departmentName == null || departmentName.equalsIgnoreCase("all")) {
                    departmentName = ""; // coi như không filter department nếu "all"
                }

                List<Student> filteredList;

                if (!departmentName.isEmpty() && !studentName.isEmpty()) {
                    filteredList = dao.FillterBoth(departmentName, studentName);
                } else if (!departmentName.isEmpty()) {
                    filteredList = dao.FillterByDepartmetName(departmentName);
                } else if (!studentName.isEmpty()) {
                    filteredList = dao.FillterByname(studentName);
                } else {
                    filteredList = dao.getAllStudent();
                }

                totalPage = (filteredList.size() + pagSize - 1) / pagSize;
                List<Student> listPagF = pagnigation(filteredList, pagIndex, pagSize);

                request.setAttribute("listStd", listPagF);
                request.setAttribute("page", pagIndex);
                request.setAttribute("totalPage", totalPage);
                request.setAttribute("nameStudent", studentName);
                request.setAttribute("departmentname", departmentName);
                request.setAttribute("home_view", "student.jsp");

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
        DepartmentDAO depDAO = new DepartmentDAO();
        StudentDAO dao = new StudentDAO();

        if (action == null) {
            action = "all";
        }

        switch (action) {
            case "edit":
                int id = Integer.parseInt(request.getParameter("studentId"));

                String name = request.getParameter("studentName");
                Date birthday = Date.valueOf(request.getParameter("birthday"));
                String gender = request.getParameter("gender");
                String address = request.getParameter("address");
                String city = request.getParameter("city");

                Department deparment = depDAO.getDepartmentByCode(request.getParameter("depCode"));

                String email = request.getParameter("email");
                String phone = request.getParameter("phone");

                Student uStudent = new Student(id, name, birthday, gender, address, city, deparment, email, phone);
                boolean update = dao.updateStudentByID(uStudent);

                if (update) {
                    response.sendRedirect("student");
                } else {
                    request.setAttribute("ErrorMsg", "Fail to update student!");
                    Student editStudent = dao.getStudentById(id);
                    request.setAttribute("editStudent", editStudent);
                    request.setAttribute("home_view", "student.jsp");
                    request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                }
                break;

            case "delete":
                int dId = Integer.parseInt(request.getParameter("studentId"));
                Boolean deleteSuccess = dao.deleteStudentById(dId);

                HttpSession session = request.getSession();
                if (deleteSuccess) {
                    session.setAttribute("message", "Student deleted successfully!");
                    session.setAttribute("messageType", "success");
                } else {
                    session.setAttribute("message", "Failed to delete student!");
                    session.setAttribute("messageType", "error");
                }
                response.sendRedirect("student");
                break;
            case "add":
                String sName = request.getParameter("studentName");
                Date sBirthday = Date.valueOf(request.getParameter("birthdate"));
                String sGender = request.getParameter("gender");
                String sAddress = request.getParameter("address");
                String sCity = request.getParameter("city");
                String sDepartment = request.getParameter("department");

                Department department = depDAO.getDepartmentByCode(sDepartment);
                String sEmail = request.getParameter("email");
                String sPhone = request.getParameter("phone");

                Student aStudent = new Student(sName, sBirthday, sGender, sAddress, sCity, department, sEmail, sPhone);
                boolean addSuccess = dao.insertNewStudent(aStudent);

                HttpSession aSession = request.getSession();
                if (addSuccess) {
                    aSession.setAttribute("message", "Student add successfully!");
                    aSession.setAttribute("messageType", "success");
                } else {
                    aSession.setAttribute("message", "Failed to add student!");
                    aSession.setAttribute("messageType", "error");
                }
                response.sendRedirect("student");

        }
    }

    public List<Student> pagnigation(List<Student> list, int pageIndex, int pagsize) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        int StudentIndexBegin = (pageIndex - 1) * pagsize;

        if (StudentIndexBegin >= list.size()) {
            return null;
        }

        int StudentIndexLast = (pageIndex * pagsize);

        if (StudentIndexLast > list.size()) {
            StudentIndexLast = list.size();
        }

        return list.subList(StudentIndexBegin, StudentIndexLast);
    }
}
