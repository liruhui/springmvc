
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<body>
<h2>springmvc的参数接受 key=value普通参数</h2>
<form action="/params_1">
    <input type="text" name="username"/> <br>
    <input type="text" name="age"> <br>
    <input type="submit" value="提交">
</form>

<h2>springmvc的参数接受 key=value 数组参数</h2>
<form action="/params_2">
    <input type="checkbox" name="hobby" value="足球"/>
    <input type="checkbox" name="hobby" value="篮球"/>
    <input type="checkbox" name="hobby" value="乒乓球"/>
    <input type="checkbox" name="hobby" value="排球"/>
    <input type="submit" value="提交">
</form>

<h2>springmvc的参数接受 key=value 自定义类型</h2>
<form action="/params_3">
    <input type="text" name="username"><br>
    <input type="text" name="age"><br>
    <input type="text" name="married"><br>
    <input type="text" name="address"><br>
    <input type="text" name="email"><br>
    <input type="submit" value="提交">
</form>



<h2>springmvc的参数接受 key=value 包装类</h2>
<form action="/params_4">
    <input type="text" name="person.username"><br>
    <input type="text" name="person.age"><br>
    <input type="text" name="person.married"><br>
    <input type="text" name="person.address"><br>
    <input type="text" name="person.email"><br>
    <input type="submit" value="提交">
</form>


<h2>springmvc的参数接受 key=value list集合</h2>
<form action="/params_4">
    <input type="text" name="list[0].username"><br>
    <input type="text" name="list[0].age"><br>
    <input type="text" name="list[0].married"><br>
    <input type="text" name="list[0].address"><br>
    <input type="text" name="list[0].email"><br>

    <input type="text" name="list[1].username"><br>
    <input type="text" name="list[1].age"><br>
    <input type="text" name="list[1].married"><br>
    <input type="text" name="list[1].address"><br>
    <input type="text" name="list[1].email"><br>
    <input type="submit" value="提交">
</form>


<h2>springmvc的参数接受 key=value Map集合</h2>
<form action="/params_5">
    <input type="text" name="map[username]"><br>
    <input type="text" name="map[age]"><br>
    <input type="text" name="map[married]"><br>
    <input type="text" name="map[address]"><br>
    <input type="text" name="map[email]"><br>
    <input type="submit" value="提交">
</form>



<h2>springmvc的参数接受 Rest风格</h2>
<form action="/xxx/mayun/yyyy/60">
    <input type="submit" value="提交">
</form>



<h2>springmvc的参数接受 post请求参数</h2>
<form action="/post_params" method="post">
    <input type="text" name="username"><br>
    <input type="text" name="age"><br>
    <input type="submit" value="提交">
</form>


<h2>springmvc的参数接受 servletAPI</h2>
<form action="/servlet_api" method="get">
    <input type="text" name="name"><br>
    <input type="text" name="age"><br>
    <input type="submit" value="提交">
</form>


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
</body>
</html>
