<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<div class="page-header">
    <div>
        <h1 class="title">Classes Management</h1>
        <p class="subtitle">Manage all classes, schedules, and assignments.</p>
    </div>
    <div class="header-buttons">
        <a href="classes?action=add" class="btn-add-new">
            <i class='bx bx-plus'></i> Add New Class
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
            <i class='bx bxs-calendar-event'></i>
        </div>
        <div class="stat-info">
            <h3 id="displayedCount">${totalClasses}</h3>
            <p>Total Classes</p>
        </div>
    </div>
    <div class="stat-card">
        <div class="icon-wrapper cyan">
            <i class='bx bxs-calendar'></i>
        </div>
        <div class="stat-info">
            <h3>${totalSemesters}</h3>
            <p>Total Semesters</p>
        </div>
    </div>
</div>

<div class="table-container">
    <div class="table-header">
        <h3>All Classes</h3>
        <div class="table-filters">
            <div class="search-wrapper">
                <i class='bx bx-search'></i>
                <input type="text" id="searchInput" placeholder="Search by course, code, or lecturer...">
            </div>
            <select id="semesterFilter">
                <option value="">All Semesters</option>
                <c:forEach var="sem" items="${listSemesters}">
                    <option value="${sem.code} - ${sem.year}">${sem.code} - ${sem.year}</option>
                </c:forEach>
            </select>
            <select id="lecturerFilter">
                <option value="">All Lecturers</option>
                <c:forEach var="lec" items="${listLecturers}">
                    <option value="${lec.name}">${lec.name}</option>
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
                <th>#</th>
                <th>Course Title</th>
                <th>Class Code</th>
                <th>Lecturer</th>
                <th>Semester</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody id="classTableBody">
            <c:forEach var="cls" items="${listClasses}" varStatus="loop">
                <tr class="class-row" 
                    data-course="${cls.course.title}" 
                    data-code="${cls.code}"
                    data-lecturer="${cls.lecturer.name}"
                    data-semester="${cls.semester.code} - ${cls.semester.year}"
                    data-department="${cls.course.department.name}">
                    <td>${loop.count}</td>
                    <td>
                        <div class="dept-info">
                            <c:set var="nameParts" value="${fn:split(cls.course.title, ' ')}" />
                            <c:set var="initials" value="" />
                            <c:if test="${fn:length(nameParts) > 0}">
                                <c:set var="initials" value="${fn:substring(nameParts[0], 0, 1)}" />
                            </c:if>
                            <c:if test="${fn:length(nameParts) > 1}">
                                <c:set var="initials" value="${initials}${fn:substring(nameParts[1], 0, 1)}" />
                            </c:if>

                            <c:set var="hash" value="${cls.course.title.hashCode()}" />
                            <c:set var="absHash" value="${hash < 0 ? hash * -1 : hash}" />
                            <c:set var="colorCode" value="${absHash % 999999}" />

                            <div class="dept-icon" style="background-color: #${colorCode}">
                                <span>${initials}</span>
                            </div>

                            <div class="dept-name">
                                <p>${cls.course.title}</p>
                                <small>${cls.course.department.name}</small>
                            </div>
                        </div>
                    </td>

                    <td>
                        <p style="font-weight: 600; color: #333;">${cls.code}</p>
                    </td>

                    <td>
                        <div class="head-info">
                            ${cls.lecturer.name}
                        </div>
                    </td>
                    <td>
                        ${cls.semester.code} - ${cls.semester.year}
                    </td>

                    <td>
                        <div class="action-buttons">
                            <a href="classes?action=view&id=${cls.id}" class="btn-action edit" title="View Details">
                                <i class='bx bx-show'></i>
                            </a>
                            <a href="classes?action=edit&id=${cls.id}" class="btn-action edit" title="Edit">
                                <i class='bx bx-edit'></i>
                            </a>
                            <a href="classes?action=delete&id=${cls.id}" class="btn-action delete" title="Delete">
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
        <p style="margin-top: 10px; font-size: 16px;">No classes found matching your filters.</p>
    </div>
</div>

<script>
    const searchInput = document.getElementById('searchInput');
    const semesterFilter = document.getElementById('semesterFilter');
    const lecturerFilter = document.getElementById('lecturerFilter');
    const classRows = document.querySelectorAll('.class-row'); 
    const displayedCount = document.getElementById('displayedCount');
    const noResultsMessage = document.getElementById('noResultsMessage');
    const tableBody = document.getElementById('classTableBody'); 
    ${totalClasses};

    function filterClasses() {
        const searchTerm = searchInput.value.toLowerCase().trim();
        const selectedSemester = semesterFilter.value.toLowerCase();
        const selectedLecturer = lecturerFilter.value.toLowerCase();
        let visibleCount = 0;

        classRows.forEach(row => {
            const course = row.getAttribute('data-course').toLowerCase();
            const code = row.getAttribute('data-code').toLowerCase();
            const lecturer = row.getAttribute('data-lecturer').toLowerCase();
            const semester = row.getAttribute('data-semester').toLowerCase();
            const department = row.getAttribute('data-department').toLowerCase();

            const matchSearch = searchTerm === '' ||
                    course.includes(searchTerm) ||
                    code.includes(searchTerm) ||
                    lecturer.includes(searchTerm) ||
                    department.includes(searchTerm);

            const matchSemester = selectedSemester === '' ||
                    semester === selectedSemester;

            const matchLecturer = selectedLecturer === '' ||
                    lecturer === selectedLecturer;

            if (matchSearch && matchSemester && matchLecturer) {
                row.style.display = '';
                visibleCount++;
            } else {
                row.style.display = 'none';
            }
        });


        displayedCount.textContent = visibleCount;

        if (visibleCount === 0) {
            noResultsMessage.style.display = 'block';

        } else {
            noResultsMessage.style.display = 'none';

        }
    }

    function resetFilters() {
        searchInput.value = '';
        semesterFilter.value = '';
        lecturerFilter.value = '';
        filterClasses();
    }


    searchInput.addEventListener('input', filterClasses);
    semesterFilter.addEventListener('change', filterClasses);
    lecturerFilter.addEventListener('change', filterClasses);
</script>