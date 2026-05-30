package com.lab1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/product/*")
public class ProductServlet extends HttpServlet {
    private final ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        if (pathInfo == null || pathInfo.equals("/")) {
            resp.sendRedirect(req.getContextPath() + "/product/index");
            return;
        }

        String[] parts = pathInfo.split("/");
        String action = parts.length > 1 ? parts[1] : "";

        if ("index".equals(action)) {
            showIndex(out);
        } else if ("create".equals(action)) {
            showCreateForm(out);
        } else if ("edit".equals(action) && parts.length > 2) {
            int id = parseInt(parts[2]);
            Product p = productDAO.getById(id);
            if (p != null) {
                showEditForm(out, p);
            } else {
                out.println("<h3>Không tìm thấy sản phẩm</h3><a href='index'>Quay lại</a>");
            }
        } else if ("delete".equals(action) && parts.length > 2) {
            int id = parseInt(parts[2]);
            productDAO.delete(id);
            resp.sendRedirect(req.getContextPath() + "/product/index");
        } else {
            out.println("<h3>Sai đường dẫn</h3>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String pathInfo = req.getPathInfo();
        if (pathInfo == null) {
            resp.sendRedirect("index");
            return;
        }

        if (pathInfo.equals("/create")) {
            String name = req.getParameter("name");
            double price = Double.parseDouble(req.getParameter("price"));
            String desc = req.getParameter("description");
            Product newProd = new Product(0, name, price, desc);
            productDAO.add(newProd);
            resp.sendRedirect(req.getContextPath() + "/product/index");
        } else if (pathInfo.startsWith("/edit/")) {
            String[] parts = pathInfo.split("/");
            int id = parseInt(parts[2]);
            Product p = productDAO.getById(id);
            if (p != null) {
                p.setName(req.getParameter("name"));
                p.setPrice(Double.parseDouble(req.getParameter("price")));
                p.setDescription(req.getParameter("description"));
                productDAO.update(p);
            }
            resp.sendRedirect(req.getContextPath() + "/product/index");
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void showIndex(PrintWriter out) {
        out.println("<!DOCTYPE html><html><head><title>Danh sách sản phẩm</title></head><body>");
        out.println("<h2>Quản lý sản phẩm</h2>");
        out.println("<a href='create'>➕ Thêm sản phẩm</a><br/><br/>");
        out.println("<table border='1' cellpadding='5'>");
        out.println("<tr><th>ID</th><th>Tên</th><th>Giá</th><th>Mô tả</th><th>Hành động</th></tr>");
        for (Product p : productDAO.getAll()) {
            out.printf("<tr><td>%d</td><td>%s</td><td>%.2f</td><td>%s</td>", 
                        p.getId(), p.getName(), p.getPrice(), p.getDescription());
            out.printf("<td><a href='edit/%d'>Sửa</a> | <a href='delete/%d' onclick='return confirm(\"Xóa?\")'>Xóa</a></td></tr>",
                        p.getId(), p.getId());
        }
        out.println("</table></body></html>");
    }

    private void showCreateForm(PrintWriter out) {
        out.println("<!DOCTYPE html><html><head><title>Thêm sản phẩm</title></head><body>");
        out.println("<h2>Thêm sản phẩm mới</h2>");
        out.println("<form method='POST'>");
        out.println("Tên: <input type='text' name='name' required/><br/>");
        out.println("Giá: <input type='number' step='0.01' name='price' required/><br/>");
        out.println("Mô tả: <textarea name='description'></textarea><br/>");
        out.println("<input type='submit' value='Lưu'/>");
        out.println("</form><a href='index'>Quay lại</a>");
        out.println("</body></html>");
    }

    private void showEditForm(PrintWriter out, Product p) {
        out.println("<!DOCTYPE html><html><head><title>Sửa sản phẩm</title></head><body>");
        out.println("<h2>Sửa sản phẩm</h2>");
        out.println("<form method='POST'>");
        out.printf("Tên: <input type='text' name='name' value='%s' required/><br/>", p.getName());
        out.printf("Giá: <input type='number' step='0.01' name='price' value='%.2f' required/><br/>", p.getPrice());
        out.printf("Mô tả: <textarea name='description'>%s</textarea><br/>", p.getDescription());
        out.println("<input type='submit' value='Cập nhật'/>");
        out.println("</form><a href='../index'>Quay lại</a>");
        out.println("</body></html>");
    }

    private int parseInt(String s) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}