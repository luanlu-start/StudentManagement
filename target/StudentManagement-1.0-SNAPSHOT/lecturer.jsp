<%-- 
    Document   : student.jsp
    Created on : Oct 24, 2025
    Author     : Legion
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="page-header">
    <div>
        <h1 class="title">All Lecturers</h1>
        <ul class="breadcrumbs">
            <li><a href="home">Home</a></li>
            <li class="divider">/</li>
            <li><a href="#" class="active">All Lecturers</a></li>
        </ul>
    </div>
    <a href="lecturer?action=add" class="btn-add-new">
        <i class='bx bx-plus'></i> 
        Add New Lecturer
    </a>
</div>

<c:if test="${not empty sessionScope.message}">
    <div class="alert alert-${sessionScope.messageType}">
        ${sessionScope.message}
    </div>

    <c:remove var="message" scope="session" />
    <c:remove var="messageType" scope="session" />
</c:if>

<div class="filter-bar">
    <input type="text" placeholder="Search lecturer...">
    <select>
        <option value="">All Departments</option>
    </select>
    <select>
        <option value="">All Courses</option>
    </select>
</div>

<div class="user-grid">

    <c:forEach var="lecturer" items="${listLecturer}">

        <div class="user-card">

            <div class="card-avatar" style="background-color: #<c:out value='${lecturer.name.hashCode() % 999999}'/>">
                <span><c:out value="${lecturer.name.substring(0, 1).toUpperCase()}"/></span>
            </div>

            <div class="card-info">

                <h3 class="card-name">${lecturer.title} ${lecturer.name}</h3>

                <c:choose>
                    <c:when test="${not empty lecturer.department.name}">
                        <p class="card-detail">${lecturer.department.name}</p>
                    </c:when>
                    <c:otherwise>
                        <p class="card-detail">(No Department)</p>
                    </c:otherwise>
                </c:choose>

                <p class="card-detail-role">Email ${lecturer.email}</p>
            </div>

            <div class="card-buttons">
                <a href="lecturer?action=view&id=${lecturer.id}" class="btn-card btn-view">
                    <i class='bx bx-show'></i> View
                </a>
                <a href="lecturer?action=edit&id=${lecturer.id}" class="btn-card btn-edit">
                    <i class='bx bx-edit'></i> Edit
                </a>

                <a href="lecturer?action=delete&id=${lecturer.id}" class="btn-card btn-edit">
                    <i class='bx bx-trash'></i> Delete
                </a>
            </div>
        </div>

    </c:forEach>

</div>