<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="page-header">
    <div>
        <h1 class="title">Delete Semester</h1>
        <ul class="breadcrumbs">
            <li><a href="home">Home</a></li>
            <li class="divider">/</li>
            <li><a href="department?action=list">Semester</a></li>
            <li class="divider">/</li>
            <li><a href="#" class="active">Delete Semester</a></li>
        </ul>
    </div>
    <a href="lecturer" class="btn-secondary">
        <i class='bx bx-arrow-back'></i> Back to semester
    </a>
</div>

<div class="form-container">

    <p class="form-title">Semester Information</p>

    <form action="semester?action=delete" method="POST" class="form-body">

        <!--        <input type="hidden" name="action" value="edit">-->

        <div class="form-row">
            <div class="form-group">
                <label for="semesterCode">Semester Code <span>*</span></label>
                <input type="text" name="semesterCode" id="semesterCode" value="${semester.code}" readonly>
            </div>

            <div class="form-group">
                <label for="semesterID">Semester ID</label>
                <input type="text" name="semesterID" id="semesterID" value="${semester.id}" readonly>
            </div>

        </div>

        <div class="form-row">
            <div class="form-group">
                <label for="semesterYear">Semester Year</label>
                <input type="text" id="semesterYear" name="semesterYear" value="${semester.year}" readonly> 
            </div>

            <div class="form-group">
                <label for="semesterBegin">Semester Begin Date</label>
                <input type="text" id="semesterBegin" name="semesterBegin" value="${semester.beginDate}" readonly>
            </div>
        </div>

        <div class="form-row">           
            <div class="form-group">
                <label for="semesterEnd">Semester End Date</label>
                <input type="text" id="semesterEnd" name="semesterEnd" value="${semester.endDate}" readonly>
            </div>
        </div>


        <div class="form-buttons">
            
            <a href="semester?action=all" class="btn btn-cancel">Cancel</a>
            <button type="submit" class="btn btn-save">
                <i class='bx bx-save'></i> Delete Semester
            </button>
        </div>

    </form>
</div>

