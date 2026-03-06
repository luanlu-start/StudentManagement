/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.SemesterDAO;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.sql.Date;
import java.util.List;
import model.Department;

import model.Semester;
import model.Student;

/**
 *
 * @author Legion
 */
@WebServlet(name = "SemesterController", urlPatterns = {"/semester"})
public class SemesterController extends HttpServlet {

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
            out.println("<title>Servlet SemesterController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet SemesterController at " + request.getContextPath() + "</h1>");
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
        SemesterDAO semesterDAO = new SemesterDAO();

        String action = request.getParameter("action");
        if (action == null) {
            action = "all";
        }

        switch (action) {
            
            case "all":
                List<Semester> sesList = semesterDAO.getAllSemester();
                int totalSemester = sesList.size();

              

                request.setAttribute("totalSemester", totalSemester);
                List<Semester> list = semesterDAO.getAllSemester();
                request.setAttribute("semesterList", list);
                request.setAttribute("home_view", "semester.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "edit":
                int sesCode = Integer.parseInt(request.getParameter("sesCode"));
                Semester editSemester = semesterDAO.getSemesterById(sesCode);
                request.setAttribute("editSemester", editSemester);
                request.setAttribute("home_view", "editSemester.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "delete":
                int delCode = Integer.parseInt(request.getParameter("sesCode"));
                Semester delSemester = semesterDAO.getSemesterById(delCode);
                request.setAttribute("delSemester", delSemester);
                request.setAttribute("home_view", "deleteSemester.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "add":
                request.setAttribute("home_view", "createSemester.jsp");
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
        SemesterDAO sesDAO = new SemesterDAO();

        String action = request.getParameter("action");
        if (action == null) {
            action = "all";
        }

        switch (action) {
           
            case "edit":
                String sesCode = request.getParameter("semesterCode");
                int sesYear = Integer.parseInt(request.getParameter("semesterYear"));
                Date begin = Date.valueOf(request.getParameter("semesterBegin"));
                Date end = Date.valueOf(request.getParameter("semesterEnd"));
                int id = Integer.parseInt(request.getParameter("semesterID"));

                Semester uSemester = new Semester(id, sesCode, sesYear, begin, end);

                boolean update = sesDAO.updateSemestertByID(uSemester);
                if (update) {
                    response.sendRedirect("semester");
                } else {
                    request.setAttribute("ErrorMsg", "Fail to update semester!");
                    Semester editSemester = sesDAO.getSemesterById(id);
                    request.setAttribute("editSemester", editSemester);
                    request.setAttribute("home_view", "semester.jsp");
                    request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                }
                break;

            case "delete":
                int delCode = Integer.parseInt(request.getParameter("semesterID"));
                Semester delSemester = sesDAO.getSemesterById(delCode);
                request.setAttribute("delSemester", delSemester);
                request.setAttribute("home_view", "semester.jsp");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                break;
            case "add":
                String asesCode = request.getParameter("semesterCode");
                int asesYear = Integer.parseInt(request.getParameter("semesterYear"));
                Date abegin = Date.valueOf(request.getParameter("semesterBegin"));
                Date aend = Date.valueOf(request.getParameter("semesterEnd"));

                Semester aSemester = new Semester(asesCode, asesYear, abegin, aend);

                Boolean addSuccess = sesDAO.addNewSemester(aSemester);
                HttpSession asession = request.getSession();
                if (addSuccess) {
                    asession.setAttribute("message", "Semester added successfully!");
                    asession.setAttribute("messageType", "success");
                } else {
                    asession.setAttribute("message", "Failed to add new semester!");
                    asession.setAttribute("messageType", "error");
                }
                response.sendRedirect("semester");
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
