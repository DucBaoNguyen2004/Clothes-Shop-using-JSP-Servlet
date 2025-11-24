<%@include file="../layout/header.jsp" %>

    <div class="row mb-3">
        <div class="col-md-6">
            <h2>Product List</h2>
        </div>
        <div class="col-md-6 text-end">
            <c:if test="${sessionScope.user != null && sessionScope.user.role == 'admin'}">
                <a href="${pageContext.request.contextPath}/product-add" class="btn btn-success"><i
                        class="fas fa-plus"></i> Add New Product</a>
            </c:if>
        </div>
    </div>

    <div class="row">
        <!-- Sidebar -->
        <div class="col-md-3">
            <div class="list-group">
                <a href="products"
                    class="list-group-item list-group-item-action ${currentCategory == null ? 'active' : ''}">
                    All Categories
                </a>
                <c:forEach var="c" items="${categories}">
                    <a href="products?category=${c}"
                        class="list-group-item list-group-item-action ${currentCategory == c ? 'active' : ''}">
                        ${c}
                    </a>
                </c:forEach>
            </div>
        </div>

        <!-- Product Grid -->
        <div class="col-md-9">
            <div class="row">
                <c:forEach var="p" items="${productList}">
                    <div class="col-md-4 mb-4">
                        <div class="card h-100 shadow-sm">
                            <img src="${pageContext.request.contextPath}/assets/img/${p.image}"
                                class="card-img-top product-img" alt="${p.name}"
                                onerror="this.src='https://via.placeholder.com/300x200'">
                            <div class="card-body">
                                <h5 class="card-title">${p.name}</h5>
                                <p class="card-text text-muted">${p.category}</p>
                                <p class="card-text fw-bold text-primary">$${p.price}</p>
                                <p class="card-text text-truncate">${p.description}</p>
                                <p class="card-text"><small class="text-muted">Stock: ${p.stock}</small></p>

                                <form action="cart" method="post" class="mt-2">
                                    <input type="hidden" name="action" value="add">
                                    <input type="hidden" name="id" value="${p.id}">
                                    <button type="submit" class="btn btn-primary btn-sm w-100"><i
                                            class="fas fa-shopping-cart"></i> Add to Cart</button>
                                </form>
                            </div>
                            <c:if test="${sessionScope.user != null && sessionScope.user.role == 'admin'}">
                                <div class="card-footer bg-white border-top-0 d-flex justify-content-between">
                                    <a href="${pageContext.request.contextPath}/product-edit?id=${p.id}"
                                        class="btn btn-warning btn-sm"><i class="fas fa-edit"></i> Edit</a>
                                    <a href="${pageContext.request.contextPath}/product-delete?id=${p.id}"
                                        class="btn btn-danger btn-sm"
                                        onclick="return confirm('Are you sure you want to delete this product?');"><i
                                            class="fas fa-trash"></i> Delete</a>
                                </div>
                            </c:if>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </div>
    </div>

    <!-- Pagination -->
    <nav aria-label="Page navigation">
        <ul class="pagination justify-content-center">
            <c:if test="${currentPage > 1}">
                <li class="page-item">
                    <a class="page-link"
                        href="products?page=${currentPage - 1}${currentCategory != null ? '&category=' : ''}${currentCategory != null ? currentCategory : ''}">Previous</a>
                </li>
            </c:if>
            <c:forEach begin="1" end="${noOfPages}" var="i">
                <li class="page-item ${currentPage == i ? 'active' : ''}">
                    <a class="page-link"
                        href="products?page=${i}${currentCategory != null ? '&category=' : ''}${currentCategory != null ? currentCategory : ''}">${i}</a>
                </li>
            </c:forEach>
            <c:if test="${currentPage < noOfPages}">
                <li class="page-item">
                    <a class="page-link"
                        href="products?page=${currentPage + 1}${currentCategory != null ? '&category=' : ''}${currentCategory != null ? currentCategory : ''}">Next</a>
                </li>
            </c:if>
        </ul>
    </nav>

    <%@include file="../layout/footer.jsp" %>