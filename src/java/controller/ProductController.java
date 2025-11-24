package controller;

import dao.ProductDAO;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import model.Product;

@WebServlet(name = "ProductController", urlPatterns = { "/products", "/product-add", "/product-edit", "/product-delete",
        "/product-search" })
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 1, // 1 MB
        maxFileSize = 1024 * 1024 * 10, // 10 MB
        maxRequestSize = 1024 * 1024 * 100 // 100 MB
)
public class ProductController extends HttpServlet {

    private ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getServletPath();
        switch (action) {
            case "/products":
                listProducts(request, response);
                break;
            case "/product-add":
                request.getRequestDispatcher("views/product/product-add.jsp").forward(request, response);
                break;
            case "/product-edit":
                showEditForm(request, response);
                break;
            case "/product-delete":
                deleteProduct(request, response);
                break;
            case "/product-search":
                searchProducts(request, response);
                break;
            default:
                listProducts(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getServletPath();
        if ("/product-add".equals(action)) {
            addProduct(request, response);
        } else if ("/product-edit".equals(action)) {
            updateProduct(request, response);
        }
    }

    private void listProducts(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int page = 1;
        int recordsPerPage = 5;
        if (request.getParameter("page") != null) {
            page = Integer.parseInt(request.getParameter("page"));
        }

        String category = request.getParameter("category");
        List<Product> list;
        int noOfRecords;

        if (category != null && !category.isEmpty()) {
            list = productDAO.getProductsByCategory(category, (page - 1) * recordsPerPage, recordsPerPage);
            noOfRecords = productDAO.countProductsByCategory(category);
            request.setAttribute("currentCategory", category);
        } else {
            list = productDAO.getAllProducts((page - 1) * recordsPerPage, recordsPerPage);
            noOfRecords = productDAO.countProducts();
        }

        int noOfPages = (int) Math.ceil(noOfRecords * 1.0 / recordsPerPage);
        List<String> categories = productDAO.getAllCategories();

        request.setAttribute("productList", list);
        request.setAttribute("noOfPages", noOfPages);
        request.setAttribute("currentPage", page);
        request.setAttribute("categories", categories);
        request.getRequestDispatcher("views/product/product-list.jsp").forward(request, response);
    }

    private void searchProducts(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        int page = 1;
        int recordsPerPage = 5;
        if (request.getParameter("page") != null) {
            page = Integer.parseInt(request.getParameter("page"));
        }

        List<Product> list = productDAO.searchProducts(keyword, (page - 1) * recordsPerPage, recordsPerPage);
        int noOfRecords = productDAO.countSearchProducts(keyword);
        int noOfPages = (int) Math.ceil(noOfRecords * 1.0 / recordsPerPage);

        request.setAttribute("productList", list);
        request.setAttribute("noOfPages", noOfPages);
        request.setAttribute("currentPage", page);
        request.setAttribute("keyword", keyword);
        request.getRequestDispatcher("views/product/product-search.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Product existingProduct = productDAO.getProductById(id);
        request.setAttribute("product", existingProduct);
        request.getRequestDispatcher("views/product/product-edit.jsp").forward(request, response);
    }

    private void addProduct(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        double price = Double.parseDouble(request.getParameter("price"));
        String description = request.getParameter("description");
        String category = request.getParameter("category");
        int stock = Integer.parseInt(request.getParameter("stock"));

        // Handle Image Upload
        Part filePart = request.getPart("image");
        String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
        String uploadPath = request.getServletContext().getRealPath("") + File.separator + "assets" + File.separator
                + "img";
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists())
            uploadDir.mkdirs();
        filePart.write(uploadPath + File.separator + fileName);

        Product newProduct = new Product(name, price, description, fileName, category, stock);
        productDAO.addProduct(newProduct);
        response.sendRedirect("products");
    }

    private void updateProduct(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        double price = Double.parseDouble(request.getParameter("price"));
        String description = request.getParameter("description");
        String category = request.getParameter("category");
        int stock = Integer.parseInt(request.getParameter("stock"));

        // Handle Image Upload (Optional if empty)
        Part filePart = request.getPart("image");
        String fileName = "";
        if (filePart != null && filePart.getSize() > 0) {
            fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
            String uploadPath = request.getServletContext().getRealPath("") + File.separator + "assets" + File.separator
                    + "img";
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists())
                uploadDir.mkdirs();
            filePart.write(uploadPath + File.separator + fileName);
        } else {
            // Keep old image
            Product oldProduct = productDAO.getProductById(id);
            fileName = oldProduct.getImage();
        }

        Product product = new Product(id, name, price, description, fileName, category, stock);
        productDAO.updateProduct(product);
        response.sendRedirect("products");
    }

    private void deleteProduct(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        productDAO.deleteProduct(id);
        response.sendRedirect("products");
    }
}
