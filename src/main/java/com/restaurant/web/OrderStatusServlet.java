package com.restaurant.web;

import com.restaurant.model.Order;
import com.restaurant.model.OrderItem;
import com.restaurant.service.OrderService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "OrderStatusServlet", urlPatterns = {"/order-status"})
public class OrderStatusServlet extends HttpServlet {

    private final OrderService orderService = OrderService.getInstance();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idParam = request.getParameter("id");
        response.setContentType("text/html;charset=UTF-8");
        String contextPath = request.getContextPath();

        try (PrintWriter out = response.getWriter()) {
            HtmlUtil.printHeader(out, "Order Status", contextPath);

            if (idParam == null || idParam.trim().isEmpty()) {
                out.println("<section class=\"card\">");
                out.println("<h1 class=\"card-title\">Order ID missing</h1>");
                out.println("<a href=\"" + contextPath + "/menu\" class=\"btn-secondary\">Back to Menu</a>");
                out.println("</section>");
                HtmlUtil.printFooter(out);
                return;
            }

            long id;
            try {
                id = Long.parseLong(idParam);
            } catch (NumberFormatException e) {
                out.println("<section class=\"card\">");
                out.println("<h1 class=\"card-title\">Invalid Order ID</h1>");
                out.println("<a href=\"" + contextPath + "/menu\" class=\"btn-secondary\">Back to Menu</a>");
                out.println("</section>");
                HtmlUtil.printFooter(out);
                return;
            }

            Order order = orderService.getOrder(id);

            if (order == null) {
                out.println("<section class=\"card\">");
                out.println("<h1 class=\"card-title\">Order Not Found</h1>");
                out.println("<a href=\"" + contextPath + "/menu\" class=\"btn-secondary\">Back to Menu</a>");
                out.println("</section>");
            } else {
                out.println("<section class=\"card\">");
                out.println("<h1 class=\"card-title\">Order Status</h1>");
                out.println("<p>Order ID: <strong>" + order.getId() + "</strong></p>");
                out.println("<p>Current status: <strong>" + order.getStatus() + "</strong></p>");

                out.println("<table class=\"menu-table\">");
                out.println("<thead><tr><th>Item</th><th>Qty</th><th>Price (₹)</th><th>Total (₹)</th></tr></thead>");
                out.println("<tbody>");
                for (OrderItem item : order.getItems()) {
                    out.println("<tr>");
                    out.println("<td>" + HtmlUtil.escape(item.getFoodItem().getName()) + "</td>");
                    out.println("<td>" + item.getQuantity() + "</td>");
                    out.println("<td>" + String.format("%.2f", item.getFoodItem().getPrice()) + "</td>");
                    out.println("<td>" + String.format("%.2f", item.getLineTotal()) + "</td>");
                    out.println("</tr>");
                }
                out.println("</tbody>");
                out.println("</table>");

                out.println("<div class=\"bill\">");
                out.println("<span class=\"bill-label\">Total Bill:</span>");
                out.println("<span class=\"bill-amount\">₹" + String.format("%.2f", order.getTotalAmount()) + "</span>");
                out.println("</div>");

                out.println("<div class=\"actions\">");
                out.println("<a href=\"" + contextPath + "/menu\" class=\"btn-secondary\">Back to Menu</a>");
                out.println("</div>");

                out.println("</section>");

                if (!order.getStatus().name().equals("COMPLETED")) {
                    out.println("<script>setTimeout(function(){ window.location.reload(); }, 3000);</script>");
                }
            }

            HtmlUtil.printFooter(out);
        }
    }
}
