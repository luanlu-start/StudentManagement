<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="page-header">
    <div>
        <h1 class="title">Edit Semester</h1>
        <ul class="breadcrumbs">
            <li><a href="home">Home</a></li>
            <li class="divider">/</li>
            <li><a href="semester?action=list">Semester</a></li>
            <li class="divider">/</li>
            <li><a href="#" class="active">Edit Semester</a></li>
        </ul>
    </div>
    <a href="semester" class="btn-secondary">
        <i class='bx bx-arrow-back'></i> Back to Semester
    </a>
</div>

<div class="form-container">

    <p class="form-title">Semester Information</p>

    <form action="semester" method="POST" class="form-body">

        <input type="hidden" name="action" value="edit">

        <div class="form-row">
            <div class="form-group">
                <label for="semesterCode">Semester Code <span>*</span></label>
                <input type="text" id="semesterCode" name="semesterCode" 
                       value="${editSemester.code}" required>
            </div>

        </div>

        <div class="form-row">
            <div class="form-group">
                <label for="semesterID">Semester ID (Read-only)</label>
                <input type="text" id="semesterID" name="semesterID" 
                       value="${editSemester.id}" readonly 
                       style="background-color: #f8f8f8;">
            </div>
            <div class="form-group">
                <label for="semesterBegin">Begin Date</label>
                <input type="text" id="semesterBegin" name="semesterBegin" 
                       value="${editSemester.beginDate}" placeholder="Enter semester's begin date"
              
       pattern="[0-9]{4}-[0-9]{2}-[0-9]{2}" 
       title="Date must be in format YYYY-MM-DD"
       placeholder = "YYYY-MM-DD" required>
            </div>
            <div class="form-group">
                <label for="semesterYear">Year</label>
                  <input type="number" id="semesterYear" name="semesterYear" 
                        value="${editSemester.year}" placeholder="Enter Years"
                
           min=1997 max="2100" step="1" required
           placeholder="e.g. 2025">
            </div>

        </div>


        <div class="form-row">
            <div class="form-group">
                <label>End Date</label>
                <input  id="semesterEnd" name="semesterEnd" 
                        value="${editSemester.endDate}" placeholder="Enter semester's end date"
               
       pattern="[0-9]{4}-[0-9]{2}-[0-9]{2}"
       title="Date must be in format YYYY-MM-DD"
       placeholder="YYYY-MM-DD" required>
            </div>
        </div>

        <div class="form-buttons">
            <a href="semester?action=all" class="btn btn-cancel">Cancel</a>
            <input type="hidden" name="semesterID" value="${editSemester.id}">
            <button type="submit" class="btn btn-save">
                <i class='bx bx-save'></i> Update Semester
            </button>
        </div>

    </form>
</div>

