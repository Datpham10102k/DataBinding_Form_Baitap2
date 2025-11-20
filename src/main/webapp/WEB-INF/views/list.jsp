<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<meta charset="UTF-8">
<h2>Danh sách bài hát</h2>

<a href="/upload">Upload bài hát mới</a><br><br>

<table border="1" cellpadding="5">
    <tr>
        <th>Tên bài hát</th>
        <th>Nghệ sĩ</th>
        <th>Thể loại</th>
        <th>File</th>
    </tr>

    <c:forEach var="s" items="${songs}">
        <tr>
            <td>${s.name}</td>
            <td>${s.artist}</td>
            <td>${s.genre}</td>
            <td><a href="/${s.filePath}" download>Download</a></td>
        </tr>
    </c:forEach>
</table>
