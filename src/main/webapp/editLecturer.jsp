<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="page-header">
    <div>
        <h1 class="title">Edit Lecturer</h1>
        <ul class="breadcrumbs">
            <li><a href="home">Home</a></li>
            <li class="divider">/</li>
            <li><a href="department?action=list">Lecturers</a></li>
            <li class="divider">/</li>
            <li><a href="#" class="active">Edit Lecturer</a></li>
        </ul>
    </div>
    <a href="lecturer" class="btn-secondary">
        <i class='bx bx-arrow-back'></i> Back to Lecturers
    </a>
</div>

<div class="form-container">

    <p class="form-title">Lecturer Information</p>

    <form action="lecturer" method="POST" class="form-body">

        <input type="hidden" name="action" value="edit">

        <div class="form-row">
            <div class="form-group">
                <label for="lecturerID">Lecturer ID <span>*</span></label>
                <input type="text" id="lecturerID" name="lecturerID" value="${lecturer.id}" readonly>
            </div>
            <div class="form-group">
                <label for="lecturerName">Lecturer Name</label>
                <input type="text" id="lecturerName" name="lecturerName" value="${lecturer.name}" required>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label for="departmentHead">Email</label>
                <input type="email" id="email" name="email" value="${lecturer.email}">
            </div>
              <div class="form-group">
                <label class="form-label">Department</label>
                <select class="form-select" aria-label="Default select example" name="depCode">
                    <c:forEach items="${departmentList}" var="dep">
                        <option value="${dep.code}" <c:if test="${lecturer.department.code == dep.code}">selected</c:if>>${dep.name}</option>
                    </c:forEach>
                </select>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label for="title">Title</label>
                <input type="text" id="title" name="title" value="${lecturer.title}">
            </div>
            <div class="form-group">
                <label for="phone">Phone</label>
                <input type="text" id="phone" name="phone" value="${lecturer.phone}">
            </div>
        </div>

        <div class="form-buttons">
            <a href="lecturer?action=all" class="btn btn-cancel">Cancel</a>
            <button type="submit" class="btn btn-save">
                <i class='bx bx-save'></i> Update Lecturer
            </button>
        </div>

    </form>
</div>

