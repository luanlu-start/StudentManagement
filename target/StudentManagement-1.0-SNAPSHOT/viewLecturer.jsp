<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>


<div class="page-header">
    <div>
        <h1 class="title">Lecturer Information</h1>
        <ul class="breadcrumbs">
            <li><a href="home">Home</a></li>
            <li class="divider">/</li>
            <li><a href="lecturer?action=all">Lecturer</a></li>
            <li class="divider">/</li>
            <li><a href="#" class="active">${lecturer.name}</a></li>
        </ul>
    </div>
    <a href="lecturer?action=all" class="btn-secondary">
        <i class='bx bx-arrow-back'></i> Back to Lecturers
    </a>
</div>

<div class="profile-header-card">

    <c:set var="hash" value="${lecturer.name.hashCode()}" />
    <c:set var="absHash" value="${hash < 0 ? hash * -1 : hash}" />
    <c:set var="colorCode" value="${absHash % 999999}" />

    <div class="profile-avatar-lg" style="background-color: #${colorCode}">
        ${fn:substring(lecturer.name, 0, 1)}
    </div>

    <div class="profile-header-info">
        <h2 class="profile-name">${lecturer.title} ${lecturer.name}</h2>

        <p class="profile-department">${lecturer.department.name}</p>
    </div>

    <div class="profile-header-actions">
        <a href="lecturer?action=edit&id=${lecturer.id}" class="btn btn-edit-profile">
            <i class='bx bx-edit'></i> Edit Profile
        </a>
    </div>
</div>

<div class="profile-content-card">
    <div class="profile-tabs">
        <a href="#" class="tab-item active"><i class='bx bxs-user'></i> Overview</a>
    </div>

    <div class="tab-content" id="overview">
        <div class="info-section">
            <h4 class="section-title">Personal Information</h4>
            <div class="info-grid">
                <div class="info-item">
                    <p>Full Name</p>
                    <span>${lecturer.name}</span>
                </div>
                <div class="info-item">
                    <p>Lecturer ID</p>
                    <span>${lecturer.id}</span>
                </div>
                <div class="info-item">
                    <p>Department</p>
                    <span>${lecturer.department.name}</span>
                </div>
                <div class="info-item">
                    <p>Title</p>
                    <span>${lecturer.title}</span>
                </div>
                <div class="info-item">
                    <p>Phone</p>
                    <span>${lecturer.phone}</span>
                </div>
                <div class="info-item">
                    <p>Email</p>
                    <span>${lecturer.email}</span>
                </div>            
            </div>
        </div>
    </div>
</div>