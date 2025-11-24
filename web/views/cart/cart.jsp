<%@page contentType="text/html" pageEncoding="UTF-8" %>
    <%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!DOCTYPE html>
        <html>

        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
            <title>Shopping Cart</title>
            <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        </head>

        <body>
            <jsp:include page="../layout/header.jsp" />

            <div class="container mt-5">
                <h1 class="mb-4">Shopping Cart</h1>

                <c:if test="${empty sessionScope.cart or empty sessionScope.cart.items}">
                    <div class="alert alert-info">
                        Your cart is empty. <a href="products" class="alert-link">Continue Shopping</a>
                    </div>
                </c:if>

                <c:if test="${not empty sessionScope.cart and not empty sessionScope.cart.items}">
                    <table class="table table-bordered table-hover">
                        <thead class="table-light">
                            <tr>
                                <th>Image</th>
                                <th>Product</th>
                                <th>Price</th>
                                <th>Quantity</th>
                                <th>Total</th>
                                <th>Action</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${sessionScope.cart.items}" var="item">
                                <tr>
                                    <td>
                                        <img src="${item.product.image}" alt="${item.product.name}"
                                            style="width: 80px; height: auto;">
                                    </td>
                                    <td>${item.product.name}</td>
                                    <td>$${item.product.price}</td>
                                    <td>
                                        <form action="cart" method="post" class="d-flex align-items-center">
                                            <input type="hidden" name="action" value="update">
                                            <input type="hidden" name="id" value="${item.product.id}">
                                            <input type="number" name="quantity" value="${item.quantity}" min="1"
                                                class="form-control me-2" style="width: 80px;">
                                            <button type="submit" class="btn btn-sm btn-primary">Update</button>
                                        </form>
                                    </td>
                                    <td>$${item.totalPrice}</td>
                                    <td>
                                        <a href="cart?action=remove&id=${item.product.id}" class="btn btn-sm btn-danger"
                                            onclick="return confirm('Are you sure you want to remove this item?');">Remove</a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                        <tfoot>
                            <tr>
                                <td colspan="4" class="text-end fw-bold">Grand Total:</td>
                                <td colspan="2" class="fw-bold">$${sessionScope.cart.totalMoney}</td>
                            </tr>
                        </tfoot>
                    </table>

                    <div class="d-flex justify-content-between">
                        <a href="products" class="btn btn-secondary">Continue Shopping</a>
                        <a href="#" class="btn btn-success">Checkout</a>
                    </div>
                </c:if>
            </div>

            <jsp:include page="../layout/footer.jsp" />
            <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
        </body>

        </html>