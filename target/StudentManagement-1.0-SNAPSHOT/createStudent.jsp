<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="page-header">
    <div>
        <h1 class="title">Add New User</h1>
        <ul class="breadcrumbs">
            <li><a href="home">Home</a></li>
            <li class="divider">/</li>
            <li><a href="user?action=all">Users</a></li>
            <li class="divider">/</li>
            <li><a href="#" class="active">Add New User</a></li>
        </ul>
    </div>
    <a href="user?action=all" class="btn-secondary">
        <i class='bx bx-arrow-back'></i> Back to Users
    </a>
</div>

<div class="form-container">
    <p class="form-title">User Account Information</p>

    <form action="user?action=add" method="POST" class="form-body">

        <div class="form-row">
            <div class="form-group">
                <label for="username">Username <span>*</span></label>
                <input type="text" name="username" id="username" required>
            </div>
            <div class="form-group">
                <label for="roleSelect" class="form-label">Role <span>*</span></label>
                <select class="form-select" name="role" id="roleSelect" required>
                    <option value="teacher" selected>Teacher</option>
                    <option value="admin">Admin</option>
                </select>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label for="password">Password<span>*</span></label>
                <input type="password" id="password" name="password" required>
            </div>
            <div class="form-group">
                <label for="confirmPassword">Confirm Password <span>*</span></label>
                <input type="password" id="confirmPassword" name="confirmPassword" required>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group" id="lecturerFormGroup">
                <label for="lecturerSelect" class="form-label">Link to Lecturer <span>*</span></label>
                <select class="form-select" name="lecturerId" id="lecturerSelect" required>
                    <option value="">-- Select Lecturer --</option>
                    
                    <c:forEach items="${listLecturers}" var="lec">
                        <option value="${lec.id}">${lec.title} ${lec.name} (${lec.email})</option>
                    </c:forEach>
                </select>
            </div>
            <div class="form-group">
                </div>
        </div>

        <div class="form-buttons">
            <a href="user?action=all" class="btn btn-cancel">Cancel</a>
            <button type="submit" class="btn btn-save">
                <i class='bx bx-save'></i> Add New User
            </button>
        </div>
    </form>
</div>

<script>
    function toggleLecturerSelect() {
        const roleSelect = document.getElementById('roleSelect');
        const lecturerGroup = document.getElementById('lecturerFormGroup');
        const lecturerSelect = document.getElementById('lecturerSelect');

        if (roleSelect.value === 'admin') {
            lecturerGroup.style.display = 'none';
            lecturerSelect.required = false;
            lecturerSelect.value = '';
        } else {
            
            lecturerGroup.style.display = 'block';
            lecturerSelect.required = true;
        }
    }

    document.getElementById('roleSelect').addEventListener('change', toggleLecturerSelect);
    
    toggleLecturerSelect();
</script>