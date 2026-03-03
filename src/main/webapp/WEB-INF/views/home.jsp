<%--
  Created by IntelliJ IDEA.
  User: dampl
  Date: 03/03/2026
  Time: 1:31 pm
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<div class="home">
    <h1>Welcome to Caculator</h1>
    <form action="caculator" method="post">
        number 1: <input type="number" name="number1">
        <br>
       number 2: <input type="number" name="number2">
        <br>
        <button type="submit" name="operation" value="add">+</button>
        <button type="submit" name="operation" value="sub">-</button>
        <button type="submit" name="operation" value="mul">*</button>
        <button type="submit" name="operation" value="div">/</button>
    </form>

result: ${result}


</div>
</body>
</html>
