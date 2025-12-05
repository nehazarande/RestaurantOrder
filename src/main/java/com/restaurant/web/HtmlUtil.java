package com.restaurant.web;

import java.io.PrintWriter;

public class HtmlUtil {

    public static void printHeader(PrintWriter out, String title, String contextPath) {
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"en\">");
        out.println("<head>");
        out.println("<meta charset=\"UTF-8\">");
        out.println("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
        out.println("<title>" + escape(title) + "</title>");
        out.println("<link rel=\"stylesheet\" href=\"" + contextPath + "/static/css/style.css\">");
        out.println("</head>");
        out.println("<body>");
        out.println("<header class=\"navbar\">");
        out.println("<div class=\"navbar-brand\">Smart Bites</div>");
        out.println("</header>");
        out.println("<main class=\"container\">");
    }

    public static void printFooter(PrintWriter out) {
        out.println("</main>");
        out.println("<footer class=\"footer\">");
        out.println("<span>&copy; 2025 Smart Bites Restaurant</span>");
        out.println("</footer>");
        out.println("</body>");
        out.println("</html>");
    }

    public static String escape(String text) {
        if (text == null) {
            return "";
        }
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;");
    }
}
