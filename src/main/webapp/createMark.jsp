<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<div class="page-header">
    <div>
        <h1 class="title">Add New Mark</h1>
        <ul class="breadcrumbs">
            <li><a href="home">Home</a></li>
            <li class="divider">/</li>
            <li><a href="mark?action=all">Marks</a></li>
            <li class="divider">/</li>
            <li><a href="#" class="active">Add Mark</a></li>
        </ul>
    </div>

    <c:choose>
        <c:when test="${not empty classId}">
            <a href="mark?action=viewByClass&classId=${classId}" class="btn-secondary">
                <i class='bx bx-arrow-back'></i> Back to Gradebook
            </a>
        </c:when>
        <c:otherwise>
            <a href="mark?action=all" class="btn-secondary">
                <i class='bx bx-arrow-back'></i> Back to Marks
            </a>
        </c:otherwise>
    </c:choose>
</div>

<c:if test="${not empty sessionScope.error}">
    <div class="alert alert-error">
        ${sessionScope.error}
    </div>
    <c:remove var="error" scope="session" />
</c:if>

<div class="form-container">
    <p class="form-title">Enter Mark Details</p>

    <form action="mark" method="POST" class="form-body">
        <input type="hidden" name="action" value="create">

        <c:if test="${not empty classId}">
            <input type="hidden" name="classId" value="${classId}">
        </c:if>

        <div class="form-row">
            <div class="form-group">
                <label for="enrollId">Student Enrollment <span>*</span></label>
                <select id="enrollId" name="enrollId" class="form-select" required>
                    <option value="" disabled selected>-- Select Student & Course --</option>
                    <c:forEach var="en" items="${allEnrollment}">
                        <option value="${en.id}" <c:if test="${en.id == preSelectedEnrollId}">selected</c:if>>
                            (ID: ${en.id}) ${en.student.name} - ${en.cls.course.code} - ${en.cls.semester.code}
                        </option>
                    </c:forEach>
                </select>
            </div>
        </div>


        <div class="form-row">
            <div class="form-group">
                <label for="assessmentId">Assessment <span>*</span></label>
                <select id="assessmentId" name="assessmentId" class="form-select" required>

                    <option value="" disabled <c:if test="${empty preSelectedAssessId}">selected</c:if>>-- Select Assessment --</option>

                    <c:forEach var="as" items="${allAssessment}">

                        <option value="${as.id}" <c:if test="${as.id == preSelectedAssessId}">selected</c:if>>
                            ${as.course.code} - ${as.type} (${as.weight}%)
                        </option>

                    </c:forEach>
                </select>
            </div>

            <div class="form-group">
                <label for="mark">Mark (0-100) <span>*</span></label>
                <input type="number" id="mark" name="mark" step="0.1" min="0" max="100" placeholder="E.g: 85.5" required>
            </div>
        </div>

        <div class="form-buttons">
            <c:choose>
                <c:when test="${not empty classId}">
                    <a href="mark?action=viewByClass&classId=${classId}" class="btn btn-cancel">Cancel</a>
                </c:when>
                <c:otherwise>
                    <a href="mark?action=all" class="btn btn-cancel">Cancel</a>
                </c:otherwise>
            </c:choose>
            <button type="submit" class="btn btn-save">
                <i class='bx bx-plus'></i> Add New Mark
            </button>
        </div>
    </form>
</div>