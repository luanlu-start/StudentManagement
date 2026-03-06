/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.AssessmentDAO;
import dao.ClassDAO;
import dao.CourseDAO;
import dao.EnrollmentDAO;
import dao.MarkDAO;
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
import java.util.Map;
import model.Assessment;
import model.Classes;
import model.Course;
import model.Enrollment;
import model.Mark;
import model.Student;

/**
 *
 * @author ADMIN
 */
@WebServlet(name = "MarkController", urlPatterns = {"/mark"})
public class MarkController extends HttpServlet {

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
            out.println("<title>Servlet MarkController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet MarkController at " + request.getContextPath() + "</h1>");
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
        MarkDAO markDAO = new MarkDAO();
        EnrollmentDAO enrollDAO = new EnrollmentDAO();
        AssessmentDAO assessDAO = new AssessmentDAO();
        StudentDAO stuDAO = new StudentDAO();
        ClassDAO classDAO = new ClassDAO();
        CourseDAO courseDAO = new CourseDAO();
        String action = request.getParameter("action");
        String classId = request.getParameter("classId");

        if (action == null) {
            action = "all";
        }

        switch (action) {

            case "create":
                String enrollIdParam = request.getParameter("enrollId");

                String assessIdParam = request.getParameter("assessmentId");

                List<Enrollment> allEnrollment = enrollDAO.getAllEnrollment();
                List<Assessment> allAssessment = assessDAO.getAllAssessment();

                request.setAttribute("allEnrollment", allEnrollment);
                request.setAttribute("allAssessment", allAssessment);
                request.setAttribute("classId", classId);

                if (enrollIdParam != null && !enrollIdParam.isEmpty()) {
                    try {
                        int preSelectedEnrollId = Integer.parseInt(enrollIdParam);
                        request.setAttribute("preSelectedEnrollId", preSelectedEnrollId);
                    } catch (NumberFormatException e) {
                    }
                }

                if (assessIdParam != null && !assessIdParam.isEmpty()) {
                    try {
                        int preSelectedAssessId = Integer.parseInt(assessIdParam);
                        request.setAttribute("preSelectedAssessId", preSelectedAssessId);
                    } catch (NumberFormatException e) {
                    }
                }
                request.setAttribute("home_view", "createMark.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;

            case "edit":
                try {
                    int enrollId = Integer.parseInt(request.getParameter("enrollId"));
                    int assessmentId = Integer.parseInt(request.getParameter("assessmentId"));

                    Mark mark = markDAO.getMarkById(enrollId, assessmentId);

                    request.setAttribute("mark", mark);

                    request.setAttribute("classId", classId);

                    request.setAttribute("home_view", "editMark.jsp");
                    request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                } catch (Exception e) {
                    response.sendRedirect("mark?action=all");
                }
                break;

            case "delete":
                try {
                    int enrollIdDelete = Integer.parseInt(request.getParameter("enrollId"));
                    int assessmentIdDelete = Integer.parseInt(request.getParameter("assessmentId"));

                    Mark markDelete = markDAO.getMarkById(enrollIdDelete, assessmentIdDelete);

                    request.setAttribute("mark", markDelete);

                    request.setAttribute("classId", classId);

                    request.setAttribute("home_view", "deleteMark.jsp");
                    request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                } catch (Exception e) {
                    response.sendRedirect("mark?action=all");
                }
                break;

            case "viewByClass":
                try {
                    int vClassId = Integer.parseInt(request.getParameter("classId"));
                    Classes classInfo = classDAO.getClassById(vClassId);
                    if (classInfo == null) {
                        response.sendRedirect("classes?action=all");
                        return;
                    }
                    List<Student> vstudentList = classDAO.getStudentsByClassId(vClassId);
                    List<Assessment> assessmentList = assessDAO.getAssessmentsByCourseId(classInfo.getCourse().getId());
                    Map<String, Mark> marksMap = markDAO.getMarksMapForClass(vClassId);

                    Map<Integer, Integer> studentEnrollMap = enrollDAO.getStudentEnrollmentMap(vClassId);

                    request.setAttribute("classInfo", classInfo);
                    request.setAttribute("studentList", vstudentList);
                    request.setAttribute("assessmentList", assessmentList);
                    request.setAttribute("marksMap", marksMap);

                    request.setAttribute("studentEnrollMap", studentEnrollMap); 

                    request.setAttribute("home_view", "viewClassMarks.jsp");
                    request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                } catch (Exception e) {
                    e.printStackTrace();
                    response.sendRedirect("classes?action=all");
                }
                break;

            default:
                response.sendRedirect("mark?action=all");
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
        MarkDAO markDAO = new MarkDAO();
        HttpSession session = request.getSession(); 

        String action = request.getParameter("action");
        if (action == null) {
            action = "all";
        }   
        String classId = request.getParameter("classId");
        String redirectURL = "mark?action=all"; 
        if (classId != null && !classId.isEmpty()) {
            redirectURL = "mark?action=viewByClass&classId=" + classId;
        }

        switch (action) {
            case "create":
                try {
                    int enrollId = Integer.parseInt(request.getParameter("enrollId"));
                    int assessmentId = Integer.parseInt(request.getParameter("assessmentId"));
                    double markValue = Double.parseDouble(request.getParameter("mark"));

                    if (markDAO.markExists(enrollId, assessmentId)) {
                        session.setAttribute("error", "Mark already exists for this enrollment and assessment!");                  
                        String createUrl = "mark?action=create";
                        if (classId != null && !classId.isEmpty()) {
                            createUrl += "&classId=" + classId;
                        }
                        response.sendRedirect(createUrl);
                        return;
                    }

                    boolean created = markDAO.createMark(enrollId, assessmentId, markValue);
                    if (created) {
                        session.setAttribute("success", "Mark created successfully!");
                    } else {
                        session.setAttribute("error", "Failed to create mark!");
                    }
                } catch (Exception e) {
                    session.setAttribute("error", "Invalid data for creating mark.");
                }

                response.sendRedirect(redirectURL); 
                return;

            case "edit":
                try {
                    int enrollIdEdit = Integer.parseInt(request.getParameter("enrollId"));
                    int assessmentIdEdit = Integer.parseInt(request.getParameter("assessmentId"));
                    double markValueEdit = Double.parseDouble(request.getParameter("mark"));

                    boolean updated = markDAO.updateMark(enrollIdEdit, assessmentIdEdit, markValueEdit);
                    if (updated) {
                        session.setAttribute("success", "Mark updated successfully!");
                    } else {
                        session.setAttribute("error", "Failed to update mark!");
                    }
                } catch (Exception e) {
                    session.setAttribute("error", "Invalid data for editing mark.");
                }

                response.sendRedirect(redirectURL); 
                return;

            case "delete":
                try {
                    int enrollIdDelete = Integer.parseInt(request.getParameter("enrollId"));
                    int assessmentIdDelete = Integer.parseInt(request.getParameter("assessmentId"));

                    boolean deleted = markDAO.deleteMark(enrollIdDelete, assessmentIdDelete);
                    if (deleted) {
                        session.setAttribute("success", "Mark deleted successfully!");
                    } else {
                        session.setAttribute("error", "Failed to delete mark!");
                    }
                } catch (Exception e) {
                    session.setAttribute("error", "Invalid data for deleting mark.");
                }

                response.sendRedirect(redirectURL); 
                return;

            default:
                response.sendRedirect("mark?action=all");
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
