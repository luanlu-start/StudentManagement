<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<div class="page-header">
    <div>
        <h1 class="title">Edit Mark</h1>
        <ul class="breadcrumbs">
            <li><a href="home">Home</a></li>
            <li class="divider">/</li>
            <li><a href="mark?action=all">Marks</a></li>
            <li class="divider">/</li>
            <li><a href="#" class="active">Edit Mark</a></li>
        </ul>
    </div>
    <a href="mark?action=all" class="btn-secondary">
        <i class='bx bx-arrow-back'></i> Back to Marks
    </a>
</div>

<div class="form-container">
    <p class="form-title">Update Mark Details</p>

    <form action="mark" method="POST" class="form-body">
        <input type="hidden" name="action" value="edit">
        <c:if test="${not empty classId}">
            <input type="hidden" name="classId" value="${classId}">
        </c:if>
        <input type="hidden" name="enrollId" value="${mark.enrollment.id}">
        <input type="hidden" name="assessmentId" value="${mark.assessment.id}">

        <div class="form-row">
            <div class="form-group">
                <label>Student Enrollment (Read-only)</label>
                <input type="text" value="${mark.enrollment.student.name} - ${mark.enrollment.cls.course.code}" readonly>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label>Assessment (Read-only)</label>
                <input type="text" value="${mark.assessment.type} (${mark.assessment.weight}%)" readonly>
            </div>

            <div class="form-group">
                <label for="mark">Mark (0-100) <span>*</span></label>
                <input type="number" id="mark" name="mark" value="${mark.mark}" step="0.1" min="0" max="100" required>
            </div>
        </div>

        <div class="form-buttons">
            <a href="mark?action=all" class="btn btn-cancel">Cancel</a>
            <button type="submit" class="btn btn-save">
                <i class='bx bx-save'></i> Update Mark
            </button>
        </div>
    </form>
</div>