package controller;

import dao.ProductDAO;
import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Cart;
import model.CartItem;
import model.Product;

@WebServlet(name = "CartController", urlPatterns = { "/cart" })
public class CartController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String action = request.getParameter("action");
        if (action == null) {
            action = "view";
        }

        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
        }

        ProductDAO pdao = new ProductDAO();

        try {
            switch (action) {
                case "add":
                    int id = Integer.parseInt(request.getParameter("id"));
                    int quantity = 1; // Default quantity
                    try {
                        quantity = Integer.parseInt(request.getParameter("quantity"));
                    } catch (NumberFormatException e) {
                        // Ignore, use default
                    }
                    Product p = pdao.getProductById(id);
                    if (p != null) {
                        CartItem item = new CartItem(p, quantity);
                        cart.addItem(item);
                        session.setAttribute("cart", cart);
                    }
                    response.sendRedirect("cart");
                    break;

                case "remove":
                    int idRemove = Integer.parseInt(request.getParameter("id"));
                    cart.removeItem(idRemove);
                    session.setAttribute("cart", cart);
                    response.sendRedirect("cart");
                    break;

                case "update":
                    int idUpdate = Integer.parseInt(request.getParameter("id"));
                    int quantityUpdate = Integer.parseInt(request.getParameter("quantity"));
                    CartItem itemUpdate = cart.getItemById(idUpdate);
                    if (itemUpdate != null) {
                        itemUpdate.setQuantity(quantityUpdate);
                        // If quantity is 0 or less, remove item? Or just keep it?
                        // Let's assume quantity >= 1 for now, or remove if 0
                        if (quantityUpdate <= 0) {
                            cart.removeItem(idUpdate);
                        }
                    }
                    session.setAttribute("cart", cart);
                    response.sendRedirect("cart");
                    break;

                case "view":
                default:
                    request.getRequestDispatcher("views/cart/cart.jsp").forward(request, response);
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("views/error.jsp"); // Or handle error gracefully
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}
