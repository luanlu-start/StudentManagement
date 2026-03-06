<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="page-header">
    <div>
        <h1 class="title">Add New Semester</h1>
        <ul class="breadcrumbs">
            <li><a href="home">Home</a></li>
            <li class="divider">/</li>
            <li><a href="semester?action=all">Semester</a></li>
            <li class="divider">/</li>
            <li><a href="#" class="active">Add New Semester</a></li>
        </ul>
    </div>
    <a href="semester" class="btn-secondary">
        <i class='bx bx-arrow-back'></i> Back to Semester
    </a>
</div>

<div class="form-container">

    <p class="form-title">Semester Information</p>

    <form action="semester?action=add" method="POST" class="form-body">

        <div class="form-row">

            <div class="form-group">
                <label for="semesterCode">Semester Code</label>
                <input type="text" name="semesterCode" id="semesterCode" required>
            </div>

<!--            <div class="form-group">
                <label for="semester" class="form-label">Department</label>
                <select class="form-select" aria-label="Default select example" name="department">
                    <c:forEach items="${departmentList}" var="dep">
                        <option value="${dep.code}">${dep.name}</option>
                    </c:forEach>
                </select>
            </div>-->
        </div>

        <div class="form-row">
            <div class="form-group">
                <label for="semesterBegin">Begin Date</label>
               <input type="text" id="semesterBegin" name="semesterBegin"
       pattern="[0-9]{4}-[0-9]{2}-[0-9]{2}" 
       title="Date must be in format YYYY-MM-DD"
       placeholder="YYYY-MM-DD" required>
            </div>

            <div class="form-group">
                <label for="semesterEnd">End Date</label>
               <input type="text" id="semesterEnd" name="semesterEnd"
       pattern="[0-9]{4}-[0-9]{2}-[0-9]{2}"
       title="Date must be in format YYYY-MM-DD"
       placeholder="YYYY-MM-DD" required>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label for="semesterYear">Year</label>
                <input type="number" id="semesterYear" name="semesterYear" 
           min=1997 max="2100" step="1" required
           placeholder="e.g. 2025">
            </div>
        </div>

        <div class="form-buttons">
            <a href="semester?action=all" class="btn btn-cancel">Cancel</a>
            <button type="submit" class="btn btn-save">
                <i class='bx bx-save'></i> Add New Semester
            </button>
        </div>

    </form>
</div>

