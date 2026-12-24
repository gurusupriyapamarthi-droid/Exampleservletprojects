<!DOCTYPE html>
<html>
<head>
    <title>Customer Login</title>
</head>
<body>

    <h1>Online Grocery Market</h1>
    <h2>Customer Login</h2>

   <form action="${pageContext.request.contextPath}/login"
      method="post">

    <label>Username:</label>
    <input type="text" name="username" required>

    <br><br>

    <label>Password:</label>
    <input type="password" name="password" required>

    <br><br>

    <button type="submit">Login</button>

</form>

    <%
        String error = request.getParameter("error");

        if ("1".equals(error)) {
    %>
        <p style="color:red;">
            Invalid username or password!
        </p>
    <%
        }
    %>

</body>
</html>
