<%@include file="../layout/header.jsp" %>

    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="card shadow">
                <div class="card-header bg-warning text-dark">
                    <h4>Edit Product</h4>
                </div>
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/product-edit" method="post"
                        enctype="multipart/form-data">
                        <input type="hidden" name="id" value="${product.id}">
                        <div class="mb-3">
                            <label class="form-label">Product Name</label>
                            <input type="text" name="name" class="form-control" value="${product.name}" required>
                        </div>
                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Price</label>
                                <input type="number" step="0.01" name="price" class="form-control"
                                    value="${product.price}" required>
                            </div>
                            <div class="col-md-6 mb-3">
                                <label class="form-label">Stock</label>
                                <input type="number" name="stock" class="form-control" value="${product.stock}"
                                    required>
                            </div>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Category</label>
                            <select name="category" class="form-select" required>
                                <option value="Tops" ${product.category=='Tops' ? 'selected' : '' }>Tops</option>
                                <option value="Bottoms" ${product.category=='Bottoms' ? 'selected' : '' }>Bottoms
                                </option>
                                <option value="Outerwear" ${product.category=='Outerwear' ? 'selected' : '' }>Outerwear
                                </option>
                                <option value="Accessories" ${product.category=='Accessories' ? 'selected' : '' }>
                                    Accessories</option>
                            </select>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Description</label>
                            <textarea name="description" class="form-control" rows="3">${product.description}</textarea>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Current Image</label><br>
                            <img src="${pageContext.request.contextPath}/assets/img/${product.image}" width="100"
                                class="img-thumbnail mb-2">
                            <input type="file" name="image" class="form-control" accept="image/*">
                            <small class="text-muted">Leave empty to keep current image</small>
                        </div>
                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-warning">Update Product</button>
                            <a href="${pageContext.request.contextPath}/products" class="btn btn-secondary">Cancel</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <%@include file="../layout/footer.jsp" %>