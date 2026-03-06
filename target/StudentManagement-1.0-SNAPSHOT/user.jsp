<%-- 
    Document   : user
    Created on : Oct 24, 2025, 10:46:22 AM
    Author     : Legion
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="page-header">
    <div>
        <h1 class="title">All Users</h1>
        <ul class="breadcrumbs">
            <li><a href="home">Home</a></li>
            <li class="divider">/</li>
            <li><a href="#" class="active">All Users</a></li>
        </ul>
    </div>

    <c:if test="${sessionScope.user.role == 'admin'}">
        <a href="user?action=add" class="btn-add-new">
            <i class='bx bx-plus'></i> Add New User
        </a>
    </c:if>
</div>

<div class="filter-bar">
    <input type="text" placeholder="Search users...">
    <select>
        <option value="">All Roles</option>
        <option value="admin">Admin</option>
        <option value="teacher">Teacher</option>
    </select>
    <select>
        <option value="">All Departments</option>
    </select>
</div>

<div class="user-grid">

    <c:forEach var="user" items="${listUser}">

        <div class="user-card">

            <div class="card-avatar" style="background-color: #<c:out value='${user.username.hashCode() % 999999}'/>">
                <span><c:out value="${user.username.substring(0, 1).toUpperCase()}"/></span>
            </div>

            <div class="card-info">
                <c:choose>
                    <c:when test="${not empty user.lecturer}">
                        <h3 class="card-name">${user.lecturer.name}</h3>
                    </c:when>
                    <c:otherwise>
                        <h3 class="card-name">${user.username}</h3>
                    </c:otherwise>
                </c:choose>

                <c:choose>
                    <c:when test="${not empty user.lecturer.department.name}">
                        <p class="card-detail">${user.lecturer.department.name}</p>
                    </c:when>
                    <c:otherwise>
                        <p class="card-detail">${user.role}</p>
                    </c:otherwise>
                </c:choose>

                <p class="card-detail-role">Role: ${user.role}</p>
            </div>

            <div class="card-buttons">

                <%-- Only Admin can edit or delete --%>
                <c:if test="${sessionScope.user.role == 'admin'}">               

                    <%-- Admin can not delete itself from this interface--%>
                    <c:if test="${sessionScope.user.id != user.id}">
                        <a href="user?action=delete&id=${user.id}" class="btn-card btn-view">
                            <i class='bx bx-trash'></i> Delete
                        </a>
                    </c:if>
                </c:if>
            </div>
        </div>

    </c:forEach>

</div>
