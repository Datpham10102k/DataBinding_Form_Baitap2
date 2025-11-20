<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<meta charset="UTF-8">
<h2>Upload bài hát</h2>

<c:if test="${not empty error}">
    <p style="color:red">${error}</p>
</c:if>

<form action="/upload" method="post" enctype="multipart/form-data">

    Tên bài hát: <br>
    <input type="text" name="name"><br><br>

    Nghệ sĩ thể hiện: <br>
    <input type="text" name="artist"><br><br>

    Thể loại nhạc: <br>
    <select name="genre">
        <option>Pop</option>
        <option>Rock</option>
        <option>EDM</option>
        <option>Jazz</option>
        <option>Classical</option>
    </select>
    <br><br>

    Chọn file nhạc: <br>
    <input type="file" name="file"><br><br>

    <button type="submit">Upload</button>
</form>
