
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<body>
<h2>Hello World!</h2>


<h2>springmvc的参数接受 文件上传方式一Part</h2>
<form action="/upload_part" method="post" enctype="multipart/form-data">
    <input type="file" name="avatar"><br>
    <input type="submit" value="提交">
</form>

<hr>


<h2>springmvc的参数接受 文件上传方式part 多文件上传</h2>
<form action="/multiupload_part" method="post" enctype="multipart/form-data">
    <input type="file" name="avatar" multiple><br>
    <input type="submit" value="提交">
</form>

<hr>

<h1>springmvc的文件上传方式</h1>
<form action="/mvc_upload" method="post" enctype="multipart/form-data">
    <input type="file" name="avatar" multiple>
    <input type="submit" value="提交">
</form>


<hr>

<h1>springmvc的文件上传方式</h1>
<form action="/multi_mvc_upload" method="post" enctype="multipart/form-data">
    <input type="file" name="avatar" multiple>
    <input type="submit" value="提交">
</form>


<hr>

<h1>文件上传问题一</h1>
<form action="/upload_question" method="post" enctype="multipart/form-data">
    <input type="file" name="avatar" multiple>
    <input type="submit" value="提交">
</form>




</body>
</html>
