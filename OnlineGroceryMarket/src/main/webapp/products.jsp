
<%@ page import="java.util.List" %>
<%@ page import="com.model.Product" %>

<%
    if (session.getAttribute("user") == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    List<Product> products =
        (List<Product>) request.getAttribute("products");

    String category =
        (String) request.getAttribute("category");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Products</title>

    <style>
        body {
            font-family: Arial;
            background: #f5f5f5;
            text-align: center;
        }

        .container {
            display: flex;
            flex-wrap: wrap;
            justify-content: center;
            gap: 20px;
        }

        .card {
            background: white;
            padding: 20px;
            width: 200px;
            border-radius: 10px;
            box-shadow: 0 0 5px gray;
        }

        button {
            background: green;
            color: white;
            padding: 10px;
            border: none;
            cursor: pointer;
        }

        input {
            width: 50px;
            padding: 5px;
        }
    </style>
</head>

<body>

    <h1><%= category %> Menu</h1>

    <a href="categories.jsp">Back to Categories</a>

    <a href="cart.jsp">View Cart</a>

    <div class="container">

        <%
            if (products != null && !products.isEmpty()) {

                for (Product p : products) {
        %>

        <div class="card">

            <h2><%= p.getProductName() %></h2>

            <p>Price: ₹<%= p.getPrice() %></p>

            <p>Available: <%= p.getStock() %></p>

            <form action="cart" method="post">

                <input type="hidden"
                       name="action" value="add">

                <input type="hidden"
                       name="productId"
                       value="<%= p.getProductId() %>">

                <label>Quantity:</label>

                <input type="number"
                       name="quantity"
                       value="1"
                       min="1"
                       max="<%= p.getStock() %>"
                       required>

                <br><br>

                <button type="submit">
                    Add to Cart
                </button>

            </form>

        </div>

        <%
                }

            } else {
        %>

            <h3>No products available</h3>

        <%
            }
        %>

    </div>

</body>
</html>