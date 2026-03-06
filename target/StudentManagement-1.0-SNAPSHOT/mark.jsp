<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<div class="page-header">
    <div>
        <h1 class="title">Marks Management</h1>
        <p class="subtitle">Manage all student grades and assessments.</p>
    </div>
    <div class="header-buttons">
        <a href="mark?action=create" class="btn-add-new">
            <i class='bx bx-plus'></i> Add New Mark
        </a>
    </div>
</div>

<c:if test="${not empty sessionScope.success}">
    <div class="alert alert-success">
        ${sessionScope.success}
    </div>
    <c:remove var="success" scope="session" />
</c:if>
<c:if test="${not empty sessionScope.error}">
    <div class="alert alert-error">
        ${sessionScope.error}
    </div>
    <c:remove var="error" scope="session" />
</c:if>


<div class="stat-card-grid">
    <div class="stat-card">
        <div class="icon-wrapper blue">
            <i class='bx bxs-edit-alt'></i>
        </div>
        <div class="stat-info">
            <h3 id="displayedCount">${totalMark}</h3>
            <p>Total Marks</p>
        </div>
    </div>
    <div class="stat-card">
        <div class="icon-wrapper green">
            <i class='bx bxs-user-detail'></i>
        </div>
        <div class="stat-info">
            <h3>${totalEnrollment}</h3> 
            <p>Total Enrollments</p>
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
    <div class="stat-card">
        <div class="icon-wrapper orange">
            <i class='bx bxs-notepad'></i>
        </div>
        <div class="stat-info">          
            <h3>${totalAssessment}</h3>
            <p>Total Assessments</p>
        </div>
    </div>
</div>

<div class="table-container">
    <div class="table-header">
        <h3>All Marks</h3>
        <div class="table-filters">
            <div class="search-wrapper">
                <i class='bx bx-search'></i>
                <input type="text" id="searchInput" placeholder="Search by student, course...">
            </div>
            
            <select id="courseFilter">
                <option value="">All Courses</option>
                <c:forEach var="course" items="${listCourses}">
                    <option value="${course.title}">${course.code} - ${course.title}</option>
                </c:forEach>
            </select>
            
            <select id="assessmentFilter">
                <option value="">All Assessments</option>
                <c:forEach var="as" items="${listAssessment}">
                    <option value="${as.type}">${as.type}</option>
                </c:forEach>
            </select>
            
            <button onclick="resetFilters()" class="btn-secondary" style="padding: 8px 16px;">
                <i class='bx bx-refresh'></i> Reset
            </button>
        </div>
    </div>

    <table>
        <thead>
            <tr>
                <th>Student</th>
                <th>Course</th>
                <th>Assessment</th>
                <th>Weight</th>
                <th>Mark</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody id="markTableBody">
            <c:forEach var="mark" items="${listMark}">
                <tr class="mark-row"
                    data-student="${mark.enrollment.student.name}"
                    data-course="${mark.enrollment.cls.course.title}"
                    data-assessment="${mark.assessment.type}"
                    data-course-code="${mark.enrollment.cls.course.code}"
                    >
                    <td>
                        <div class="head-info">
                            <div class="avatar">
                                <span>${fn:substring(mark.enrollment.student.name, 0, 1)}</span>
                            </div>
                            <div class="head-name">
                                <p>${mark.enrollment.student.name}</p>
                                <small>ID: ${mark.enrollment.student.id}</small>
                            </div>
                        </div>
                    </td>
                    <td>
                        <div class="dept-info">
                            <c:set var="absHash" value="${mark.enrollment.cls.course.title.hashCode() < 0 ? mark.enrollment.cls.course.title.hashCode() * -1 : mark.enrollment.cls.course.title.hashCode()}" />
                            <div class="dept-icon" style="background-color: hsl(${absHash % 360}, 70%, 45%);">
                                <span>${fn:substring(mark.enrollment.cls.course.code, 0, 2)}</span>
                            </div>
                            <div class="dept-name">
                                <p>${mark.enrollment.cls.course.title}</p>
                                <small>${mark.enrollment.cls.course.code}</small>
                            </div>
                        </div>
                    </td>
                    <td>${mark.assessment.type}</td>
                    <td>
                        <fmt:formatNumber value="${mark.assessment.weight}" maxFractionDigits="0" />%
                    </td>
                    <td>
                        <p style="font-weight: 600; color: #333;">
                            <fmt:formatNumber value="${mark.mark}" maxFractionDigits="1" />
                        </p>
                    </td>
                    <td>
                        <div class="action-buttons">
                            <a href="mark?action=edit&enrollId=${mark.enrollment.id}&assessmentId=${mark.assessment.id}" class="btn-action edit" title="Edit Mark">
                                <i class='bx bx-edit'></i>
                            </a>
                            <a href="mark?action=delete&enrollId=${mark.enrollment.id}&assessmentId=${mark.assessment.id}" class="btn-action delete" title="Delete Mark"
                               onclick="return confirm('Are you sure you want to delete this mark?');">
                                <i class='bx bx-trash'></i>
                            </a>
                        </div>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    
    <div id="noResultsMessage" style="display: none; text-align: center; padding: 40px; color: #7f8c8d;">
        <i class='bx bx-search-alt' style='font-size: 48px; opacity: 0.3;'></i>
        <p style="margin-top: 10px; font-size: 16px;">No marks found matching your filters.</p>
    </div>
</div>

<script>
    const searchInput = document.getElementById('searchInput');
    const courseFilter = document.getElementById('courseFilter');
    const assessmentFilter = document.getElementById('assessmentFilter');
    const markRows = document.querySelectorAll('.mark-row');
    const displayedCount = document.getElementById('displayedCount');
    const noResultsMessage = document.getElementById('noResultsMessage');
    const tableBody = document.getElementById('markTableBody');
    const totalMarks = ${totalMark};

    function filterMarks() {
        const searchTerm = searchInput.value.toLowerCase().trim();
        const selectedCourse = courseFilter.value.toLowerCase();
        const selectedAssessment = assessmentFilter.value.toLowerCase();
        let visibleCount = 0;

        markRows.forEach(row => {
            const student = row.getAttribute('data-student').toLowerCase();
            const course = row.getAttribute('data-course').toLowerCase();
            const courseCode = row.getAttribute('data-course-code').toLowerCase();
            const assessment = row.getAttribute('data-assessment').toLowerCase();

            const matchSearch = searchTerm === '' ||
                    student.includes(searchTerm) ||
                    course.includes(searchTerm) ||
                    courseCode.includes(searchTerm);

            const matchCourse = selectedCourse === '' ||
                    course === selectedCourse;

            const matchAssessment = selectedAssessment === '' ||
                    assessment === selectedAssessment;

            if (matchSearch && matchCourse && matchAssessment) {
                row.style.display = '';
                visibleCount++;
            } else {
                row.style.display = 'none';
            }
        });

        // Update count
        displayedCount.textContent = visibleCount;

        // Show/hide no results message
        if (visibleCount === 0) {
            noResultsMessage.style.display = 'block';
            tableBody.parentElement.style.display = 'none'; // Ẩn bảng
        } else {
            noResultsMessage.style.display = 'none';
            tableBody.parentElement.style.display = 'table'; // Hiện bảng
        }
    }

    function resetFilters() {
        searchInput.value = '';
        courseFilter.value = '';
        assessmentFilter.value = '';
        filterMarks();
    }

    // Event listeners
    searchInput.addEventListener('input', filterMarks);
    courseFilter.addEventListener('change', filterMarks);
    assessmentFilter.addEventListener('change', filterMarks);
</script>