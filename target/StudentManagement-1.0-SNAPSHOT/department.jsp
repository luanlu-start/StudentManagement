<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<div class="page-header">
    <div>
        <h1 class="title">Departments Management</h1>
        <p class="subtitle">Manage academic departments, staff, and student enrollment.</p>
    </div>
    <div class="header-buttons">
        <a href="department?action=add" class="btn-add-new">
            <i class='bx bx-plus'></i> Add Department
        </a>
    </div>
</div>

<c:if test="${not empty sessionScope.message}">
    <div class="alert alert-${sessionScope.messageType}">
        ${sessionScope.message}
    </div>

    <c:remove var="message" scope="session" />
    <c:remove var="messageType" scope="session" />
</c:if>

<div class="stat-card-grid">
    <div class="stat-card">
        <div class="icon-wrapper blue">
            <i class='bx bxs-school'></i>
        </div>
        <div class="stat-info">
            <h3>${totalDepartment}</h3>
            <p>Total Departments</p>
        </div>
    </div>
    <div class="stat-card">
        <div class="icon-wrapper green">
            <i class='bx bx-check-circle'></i>
        </div>
        <div class="stat-info">
            <h3>${totalDepartment}</h3> 
            <p>Active Departments</p>
        </div>
    </div>
    <div class="stat-card">
        <div class="icon-wrapper cyan">
            <i class='bx bxs-group'></i>
        </div>
        <div class="stat-info">
            <h3>${totalStudent}</h3>
            <p>Total Students</p>
        </div>
    </div>  
</div>

<div class="table-container">
    <div class="table-header">
        <h3>All Departments</h3>
        <div class="table-filters">
            <div class="search-wrapper">
                <i class='bx bx-search'></i>
                <input type="text" placeholder="Search departments...">
            </div>
            <select>
                <option value="">All Status</option>
                <option value="active">Active</option>
                <option value="disabled">Disabled</option>
            </select>
        </div>
    </div>

    <table>
        <thead>
            <tr class="text-center">
                <th>#</th>
                <th>Department Name</th>
                <th>Code</th>
                <th>Department Head</th>
                <th>Contact</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="dept" items="${departmentList}" varStatus="loop">
                <tr>
                    <td>${loop.count}</td>
                    <td>
                        <div class="dept-info">
                            <c:set var="nameParts" value="${fn:split(dept.name, ' ')}" />
                            <c:set var="initials" value="" />
                            <c:if test="${fn:length(nameParts) > 0}">
                                <c:set var="initials" value="${fn:substring(nameParts[0], 0, 1)}" />
                            </c:if>
                            <c:if test="${fn:length(nameParts) > 1}">
                                <c:set var="initials" value="${initials}${fn:substring(nameParts[1], 0, 1)}" />
                            </c:if>

                            <c:set var="hash" value="${dept.name.hashCode()}" />
                            <c:set var="absHash" value="${hash < 0 ? hash * -1 : hash}" />
                            <c:set var="colorCode" value="${absHash % 999999}" />

                            <div class="dept-icon" style="background-color: #${colorCode}">
                                <span>${initials}</span>
                            </div>

                            <div class="dept-name">
                                <p>${dept.name}</p>
                                <small>Established 2006</small> 
                            </div>
                        </div>
                    </td>
                    <td class="text-center">
                        <p>${dept.code}</p>
                    </td>
                    <td>
                        <div class="head-info">
                            <div class="avatar">
                                <span>${fn:substring(dept.departmentHead, 0, 1)}</span>
                            </div>
                            <div class="head-name">
                                <p>${dept.departmentHead}</p>
                                <small>${dept.email}</small>
                            </div>
                        </div>
                    </td>
                    <td>
                        <div class="contact-info">
                            <p>${dept.email}</p>
                            <small>${dept.phone}</small>
                        </div>
                    </td>
                    <td>
                        <div class="action-buttons">
                            <a href="department?action=edit&depCode=${dept.code}" class="btn-action edit">
                                <i class='bx bx-edit'></i>
                            </a>
                            <a href="department?action=delete&depCode=${dept.code}" class="btn-action delete">
                                <i class='bx bx-trash'></i>
                            </a>
                        </div>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>