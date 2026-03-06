<%-- 
    Document   : dashboard
    Created on : Oct 17, 2025, 5:27:51 PM
    Author     : Legion
--%>

<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
    }


%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <link
            <link href='https://unpkg.com/boxicons@latest/css/boxicons.min.css' rel='stylesheet'>
        <link rel="stylesheet" href="dashboard.css" />
        <link href="user.css" rel="stylesheet" type="text/css"/>
        <link href="department.css" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="form.css" />
        <link href="home.css" rel="stylesheet" type="text/css"/>
        <link href="viewStudent.css" rel="stylesheet" type="text/css"/>
        <link href="student.css" rel="stylesheet" type="text/css"/>
        <title>Uni System</title>
    </head>
    <body>
        <!-- SIDEBAR -->
        <section id="sidebar">
            <a href="home" class="brand">
                <i>
                    <img class="admin-logo" src="adminLogo.png" alt=""/>
                </i> Uni System
            </a>
            <ul class="side-menu">
                <li>
                    <a href="home" class="active"> 
                        <i class="bx bxs-dashboard icon"></i> Dashboard
                    </a>
                </li>

                <li class="divider" data-text="Academic">Academic</li>

                <li>
                    <a href="#">
                        <i class='bx bxs-user-account icon'></i> 
                        Lecturers
                        <i class="bx bx-chevron-right icon-right"></i>
                    </a>
                    <ul class="side-dropdown">
                        <li><a href="lecturer?action=all">All Lecturers</a></li>
                        <li><a href="lecturer?action=add">Add Lecturer</a></li>
                    </ul>
                </li>

                <li>
                    <a href="#">
                        <i class='bx bxs-group icon'></i> Students
                        <i class="bx bx-chevron-right icon-right"></i>
                    </a>
                    <ul class="side-dropdown">
                        <li><a href="student?action=all">All Students</a></li>
                        <li><a href="student?action=add">Add Student</a></li>
                    </ul>
                </li>

                <li>
                    <a href="#">
                        <i class='bx bxs-book-open icon'></i> Courses
                        <i class="bx bx-chevron-right icon-right"></i>
                    </a>
                    <ul class="side-dropdown">
                        <li><a href="course?action=all">All Courses</a></li>
                    </ul>
                </li>

                <li>
                    <a href="#">
                        <i class='bx bxs-calendar-event icon'></i>Class
                        <i class="bx bx-chevron-right icon-right"></i>
                    </a>
                    <ul class="side-dropdown">
                        <li><a href="classes?action=all">All Classes</a></li>
                    </ul>
                </li>

                <li>
                    <a href="#">
                        <i class='bx bxs-building-house icon'></i> Departments
                        <i class="bx bx-chevron-right icon-right"></i>
                    </a>
                    <ul class="side-dropdown">
                        <li><a href="department?action=all">All Departments</a></li>
                    </ul>
                </li>

                <li>
                    <a href="#">
                        <i class='bx bxs-notepad icon'></i> Assessments
                        <i class="bx bx-chevron-right icon-right"></i>
                    </a>
                    <ul class="side-dropdown">
                        <li><a href="assessment?action=all">All Assessments</a></li>
                    </ul>
                </li>

                <li>
                    <a href="#">
                        <i class='bx bxs-edit-alt icon'></i> 
                        Marks
                        <i class="bx bx-chevron-right icon-right"></i>
                    </a>
                    <ul class="side-dropdown">
                        <li><a href="mark?action=all">All Marks</a></li>
                    </ul>
                </li>

                <li>
                    <a href="#">
                        <i class='bx bxs-calendar icon'></i> Semesters
                        <i class="bx bx-chevron-right icon-right"></i>
                    </a>
                    <ul class="side-dropdown">
                        <li><a href="semester?action=all">All Semesters</a></li>
                    </ul>
                </li>


                <li class="divider" data-text="Administrator">Administrator</li>

                <li>
                    <a>
                        <i class='bx bx-user icon'></i> User
                        <i class="bx bx-chevron-right icon-right"></i>
                    </a>
                    <ul class="side-dropdown">
                        <li><a href="user?action=all">All User</a></li>
                    </ul>
                </li>

                <li class="logout-bottom">
                    <a href="logout" class="logout">
                        <i class='bx bx-log-out icon'></i>
                        Log Out
                    </a>
                </li>

            </ul>
        </section>
        <!-- SIDEBAR -->

        <!-- NAVBAR -->
        <section id="content">
            <nav>
                <i class="bx bx-menu toggle-sidebar"></i>
                <form action="#">
                    <div class="form-group">
                        <input type="text" placeholder="Search..." />
                        <i class="bx bx-search icon"></i>
                    </div>
                </form>
                <span class="divider"></span>
                <div class="profile">
                    <c:set var="username" value="${sessionScope.user.username}" />
                    <c:set var="initials" value="${fn:substring(username, 0, 1).toUpperCase()}" />

                    <div class="avatar">
                        <span>${initials}</span>
                    </div>
                    <span class="profile-name">${sessionScope.user.username}</span>
                    <i class='bx bx-chevron-down arrow'></i>

                    <ul class="profile-link">
                        <li>
                            <a href="#"><i class="bx bxs-user-circle icon"></i> Profile</a>
                        </li>
                        <li>
                            <a href="#"><i class="bx bxs-cog icon"></i> Settings</a>
                        </li>

                        <li>
                            <a href="logout" class="logout"><i class='bx bx-log-out icon'></i> Logout</a>
                        </li>
                    </ul>
                </div>
            </nav>
            <!-- NAVBAR -->

            <!-- MAIN -->
            <main id="dardboard-main" style="height: 88vh"> 
                <c:if test="${not empty home_view}">
                    <c:import url="${home_view}" />
                </c:if>

            </main>
            <!-- MAIN -->
        </section>

        <script src="https://cdn.jsdelivr.net/npm/apexcharts"></script>
        <script src="dashboard.js" type="text/javascript"></script>

    </body>
</html>
