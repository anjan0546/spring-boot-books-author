<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<html>
<head>
    <title>Book Form</title>
    <link rel="stylesheet" type="text/css" href="/css/style.css">
</head>
<body>
<div class="container">
    <h1>${book.id == null ? 'Add' : 'Edit'} Book</h1>
    <nav>
        <a href="/books">Back to List</a>
    </nav>

    <c:if test="${not empty errorMessage}">
        <div class="alert">${errorMessage}</div>
    </c:if>

    <form:form action="/books/save" modelAttribute="book" method="post">
        <form:hidden path="id"/>
        <div class="form-group">
            <label>Title:</label>
            <form:input path="title"/>
            <form:errors path="title" cssClass="error"/>
        </div>
        <div class="form-group">
            <label>Author:</label>
            <form:select path="author.id">
                <form:option value="" label="-- Select Author --"/>
                <form:options items="${authors}" itemValue="id" itemLabel="name"/>
            </form:select>
            <form:errors path="author.id" cssClass="error"/>
        </div>
        <div class="form-group">
            <label>Genre:</label>
            <form:input path="genre"/>
            <form:errors path="genre" cssClass="error"/>
        </div>
        <div class="form-group">
            <label>Published Year:</label>
            <form:input path="publishedYear" type="number"/>
            <form:errors path="publishedYear" cssClass="error"/>
        </div>
        <div class="form-group">
            <label>Price:</label>
            <form:input path="price" type="number" step="0.01"/>
            <form:errors path="price" cssClass="error"/>
        </div>
        <button type="submit" class="btn">Save Book</button>
    </form:form>
</div>
</body>
</html>
