package com.restaurant.web;

import com.restaurant.model.FoodItem;
import com.restaurant.service.MenuService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "MenuServlet", urlPatterns = {"/menu"})
public class MenuServlet extends HttpServlet {

    private final MenuService menuService = new MenuService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<FoodItem> items = menuService.getAllItems();

        response.setContentType("text/html;charset=UTF-8");
        String contextPath = request.getContextPath();

        try (PrintWriter out = response.getWriter()) {
            HtmlUtil.printHeader(out, "Menu", contextPath);

            out.println("<section class=\"card\">");
            out.println("<h1 class=\"card-title\">Restaurant Menu</h1>");
            out.println("<form method=\"post\" action=\"" + contextPath + "/create-order\">");
            out.println("<table class=\"menu-table\">");
            out.println("<thead><tr><th>Item</th><th>Description</th><th>Price (₹)</th><th>Quantity</th></tr></thead>");
            out.println("<tbody>");
            for (FoodItem item : items) {
                out.println("<tr>");
                out.println("<td>" + HtmlUtil.escape(item.getName()) + "</td>");
                out.println("<td>" + HtmlUtil.escape(item.getDescription()) + "</td>");
                out.println("<td>" + String.format("%.2f", item.getPrice()) + "</td>");
                out.println("<td><input type=\"number\" min=\"0\" name=\"qty_" + item.getId() + "\" value=\"0\" class=\"qty-input\"/></td>");
                out.println("</tr>");
            }
            out.println("</tbody>");
            out.println("</table>");
            out.println("<div class=\"actions\">");
            out.println("<button type=\"submit\" class=\"btn-primary\">Place Order</button>");
            out.println("</div>");
            out.println("</form>");
            out.println("</section>");

            HtmlUtil.printFooter(out);
        }
    }
}
