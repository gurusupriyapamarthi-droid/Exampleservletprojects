
<!DOCTYPE html>
<html>
<head>
    <title>Create Account</title>
</head>
<body>


    <h1>Online Grocery Market</h1>

    <h2>Customer Registration</h2>

    <form action="${pageContext.request.contextPath}/register"
      method="post">
        Username:
        <input type="text" name="username" required>
        <br><br>

        Password:
        <input type="password" name="password" required>
        <br><br>

        <button type="submit">Create Account</button>

    </form>

    <br>

    <a href="login.jsp">Already have an account? Login</a>

    <%
        if ("1".equals(request.getParameter("error"))) {
    %>
        <p style="color:red;">Username already exists!</p>
    <%
        }
    %>

</body>
</html>
