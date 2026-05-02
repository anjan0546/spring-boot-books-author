<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<html>
<head>
    <title>Author Form</title>
    <link rel="stylesheet" type="text/css" href="/css/style.css">
</head>
<body>
<div class="container">
    <h1>${author.id == null ? 'Add' : 'Edit'} Author</h1>
    <nav>
        <a href="/authors">Back to List</a>
    </nav>

    <c:if test="${not empty errorMessage}">
        <div class="alert">${errorMessage}</div>
    </c:if>

    <form:form action="/authors/save" modelAttribute="author" method="post">
        <form:hidden path="id"/>
        <div class="form-group">
            <label>Name:</label>
            <form:input path="name"/>
            <form:errors path="name" cssClass="error"/>
        </div>
        <div class="form-group">
            <label>Nationality:</label>
            <form:input path="nationality"/>
            <form:errors path="nationality" cssClass="error"/>
        </div>
        <div class="form-group">
            <label>Bio:</label>
            <form:textarea path="bio" rows="4"/>
            <form:errors path="bio" cssClass="error"/>
        </div>
        <button type="submit" class="btn">Save Author</button>
    </form:form>
</div>
</body>
</html>
