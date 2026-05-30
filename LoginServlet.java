package com.lab1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/login/form", "/login/check"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        if (req.getServletPath().equals("/login/form")) {
            out.println("<!DOCTYPE html>");
            out.println("<html><head><title>Login Form</title></head><body>");
            out.println("<h2>Đăng nhập</h2>");
            out.println("<form action='check' method='POST'>");
            out.println("<label>Username:</label> <input type='text' name='username' required/><br/>");
            out.println("<label>Password:</label> <input type='password' name='password' required/><br/>");

            out.println("<label>Giới tính:</label>");
            out.println("<input type='radio' name='gender' value='Nam'/> Nam");
            out.println("<input type='radio' name='gender' value='Nữ'/> Nữ<br/>");

            out.println("<label>Sở thích:</label>");
            out.println("<input type='checkbox' name='hobbies' value='Đọc sách'/> Đọc sách");
            out.println("<input type='checkbox' name='hobbies' value='Nghe nhạc'/> Nghe nhạc");
            out.println("<input type='checkbox' name='hobbies' value='Thể thao'/> Thể thao<br/>");

            out.println("<label>Thành phố:</label>");
            out.println("<select name='city'>");
            out.println("<option value='Hà Nội'>Hà Nội</option>");
            out.println("<option value='TP.HCM'>TP.HCM</option>");
            out.println("<option value='Đà Nẵng'>Đà Nẵng</option>");
            out.println("</select><br/>");

            out.println("<input type='submit' value='Gửi (POST)'/>");
            out.println("</form>");
            out.println("</body></html>");
        } else {
            out.println("<h3>Method GET không hỗ trợ cho /login/check. Hãy dùng POST từ form.</h3>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String gender = req.getParameter("gender");
        String city = req.getParameter("city");
        String[] hobbies = req.getParameterValues("hobbies");

        out.println("<!DOCTYPE html><html><head><title>Kết quả đăng nhập</title></head><body>");

        if (!"123".equals(password)) {
            out.println("<h3 style='color:red'>LỖI: Sai password! (phải là '123')</h3>");
            out.println("<a href='form'>Quay lại form</a>");
            out.println("</body></html>");
            return;
        }

        out.println("<h2>Thông tin đã nhận</h2>");
        out.println("<table border='1' cellpadding='5'>");
        out.println("<tr><th>Trường</th><th>Giá trị</th></tr>");
        out.println("<tr><td>Username</td><td>" + escapeHtml(username) + "</td></tr>");
        out.println("<tr><td>Password</td><td>********</td></tr>");
        out.println("<tr><td>Giới tính</td><td>" + (gender != null ? gender : "Chưa chọn") + "</td></tr>");
        out.println("<tr><td>Thành phố</td><td>" + (city != null ? city : "") + "</td></tr>");

        // Xử lý checkbox - không còn biến thừa
        String hobbiesStr = (hobbies != null && hobbies.length > 0) ? String.join(", ", hobbies) : "Không chọn sở thích nào";
        out.println("<tr><td>Sở thích</td><td>" + escapeHtml(hobbiesStr) + "</td></tr>");
        out.println("</table>");
        out.println("<br/><a href='form'>Đăng nhập lại</a>");
        out.println("</body></html>");
    }

    private String escapeHtml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
}