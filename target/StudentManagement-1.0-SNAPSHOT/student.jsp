<%-- 
    Document   : student.jsp
    Created on : Oct 24, 2025
    Author     : Legion
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="page-header">
    <div>
        <h1 class="title">All Students</h1>
        <ul class="breadcrumbs">
            <li><a href="home">Home</a></li>
            <li class="divider">/</li>
            <li><a href="#" class="active">All Students</a></li>
        </ul>
    </div>
    <a href="student?action=add" class="btn-add-new">
        <i class='bx bx-plus'></i> 
        Add New Student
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
    <form action="student" method="get">
        <input type="hidden" name="action" value="fillter"> 
        <input type="text" name="nameStudent" placeholder="Search students...">
        <select name="departmentname">
            <option value="all">All Departments</option>
            <c:forEach var="p" items="${listDepartmet}">
                <option value="${p.code}">${p.name}</option>
            </c:forEach>
        </select>
        <input type="submit" value="Search" />
    </form>
</div>

<div class="user-grid">

    <c:forEach var="student" items="${listStd}">

        <div class="user-card">

            <div class="card-avatar" style="background-color: #<c:out value='${student.name.hashCode() % 999999}'/>">
                <span><c:out value="${student.name.substring(0, 1).toUpperCase()}"/></span>
            </div>

            <div class="card-info">

                <h3 class="card-name">${student.name}</h3>

                <c:choose>
                    <c:when test="${not empty student.department.name}">
                        <p class="card-detail">${student.department.name}</p>
                    </c:when>
                    <c:otherwise>
                        <p class="card-detail">(No Department)</p>
                    </c:otherwise>
                </c:choose>

                <p class="card-detail-role">Gender: ${student.gender}</p>
            </div>

            <div class="card-buttons">
                <a href="student?action=view&id=${student.id}" class="btn-card btn-view">
                    <i class='bx bx-show'></i> View
                </a>
                <a href="student?action=edit&id=${student.id}" class="btn-card btn-edit">
                    <i class='bx bx-edit'></i> Edit
                </a>
                <a href="student?action=delete&id=${student.id}" class="btn-card btn-edit">
                    <i class='bx bx-trash'></i> Delete
                </a>
            </div>
        </div>

    </c:forEach>

    <!--    <div class="pagination">
            <ul class="pagination-list">
    <%--<c:if test="${!filter}">--%>
        <li>
    <%--<c:if test="${page-1 != 0}">--%>
        <a href="student?action=all&i=${page - 1}">&laquo; ${page - 1}</a>                        
    <%--</c:if>--%>
</li>

<li class="active">
    <a href="student?action=all&i=${page}">${page}</a>
</li>

<li>
    <%--<c:if test="${page+1 <= totalPage}">--%>
        <a href="student?action=all&i=${page + 1}">${page + 1} &raquo;</a>
    <%--</c:if>--%>
</li>

    <%--</c:if>--%>
    <%--<c:if test="${filter}">--%>
        <li>
    <%--<c:if test="${page-1 != 0}">--%>
        <a href="student?action=fillter&i=${page - 1}&nameStudent=${nameStudent}&departmentname=${departmentname}">&laquo; ${page - 1}</a>
    <%--</c:if>--%>
</li>

<li class="active">
    <a href="student?action=fillter&i=${page}&nameStudent=${nameStudent}&departmentname=${departmentname}"> ${page}</a>
</li>

<li>
    <%--<c:if test="${page+1 <= totalPage}">--%>
        <a href="student?action=fillter&i=${page + 1}&nameStudent=${nameStudent}&departmentname=${departmentname}">&laquo; ${page + 1}</a>
    <%--</c:if>--%>
</li>

    <%--</c:if>--%>
</ul>

</div>-->


</div>

<nav class="pag">
    <c:if test="${!filter}">
        <ul class="pagination">
            <c:if test="${page-1 != 0}">
                <li class="page-item"><a  class="page-link" href="student?action=all&i=${page - 1}">${page - 1}</a></li>
                </c:if>
            <li class="page-item"><a class="page-link" href="student?action=all&i=${page}">${page}</a></li>
                <c:if test="${page+1 <= totalPage}">
                <li class="page-item"><a class="page-link" href="student?action=all&i=${page + 1}">${page + 1}</a></li>
                </c:if>
        </ul>
    </c:if>
    <c:if test="${filter}">
        <ul class="pagination">
            <c:if test="${page-1 != 0}">
                <li class="page-item"><a  class="page-link" href="student?action=fillter&i=${page - 1}&nameStudent=${nameStudent}&departmentname=${departmentname}">${page - 1}</a></li>
                </c:if>
            <li class="page-item"><a class="page-link" href="student?action=fillter&i=${page}&nameStudent=${nameStudent}&departmentname=${departmentname}">${page}</a></li>
                <c:if test="${page+1 <= totalPage}">
                <li class="page-item"><a class="page-link" href="student?action=fillter&i=${page + 1}&nameStudent=${nameStudent}&departmentname=${departmentname}">${page + 1}</a></li>
                </c:if>
        </ul>
    </c:if>
</nav>