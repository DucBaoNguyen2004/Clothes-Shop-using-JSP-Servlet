package controller;

import dao.UserDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;

@WebServlet(name = "AuthController", urlPatterns = { "/login", "/register", "/logout" })
public class AuthController extends HttpServlet {

    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getServletPath();
        switch (action) {
            case "/login":
                request.getRequestDispatcher("views/auth/login.jsp").forward(request, response);
                break;
            case "/register":
                request.getRequestDispatcher("views/auth/register.jsp").forward(request, response);
                break;
            case "/logout":
                HttpSession session = request.getSession();
                session.invalidate();
                response.sendRedirect("login");
                break;
            default:
                response.sendRedirect("login");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getServletPath();
        if ("/register".equals(action)) {
            register(request, response);
        } else if ("/login".equals(action)) {
            login(request, response);
        }
    }

    private void register(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String fullname = request.getParameter("fullname");
        String email = request.getParameter("email");

        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Passwords do not match!");
            request.getRequestDispatcher("views/auth/register.jsp").forward(request, response);
            return;
        }

        if (userDAO.checkUsernameExists(username)) {
            request.setAttribute("error", "Username already exists!");
            request.getRequestDispatcher("views/auth/register.jsp").forward(request, response);
            return;
        }

        User user = new User(username, password, fullname, email, "user");
        if (userDAO.register(user)) {
            response.sendRedirect("login?success=Registered successfully");
        } else {
            request.setAttribute("error", "Registration failed!");
            request.getRequestDispatcher("views/auth/register.jsp").forward(request, response);
        }
    }

    private void login(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        User user = userDAO.login(username, password);
        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            response.sendRedirect("products");
        } else {
            request.setAttribute("error", "Invalid username or password!");
            request.getRequestDispatcher("views/auth/login.jsp").forward(request, response);
        }
    }
}
