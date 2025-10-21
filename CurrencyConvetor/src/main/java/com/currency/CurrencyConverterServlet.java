package com.currency;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/convert")
public class CurrencyConverterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        double amount = Double.parseDouble(request.getParameter("amount"));
        String currency = request.getParameter("currency");

        double convertedAmount = 0;
        String symbol = "";

        switch (currency) {
            case "USD": convertedAmount = amount * 0.012; symbol = "$"; break;
            case "EUR": convertedAmount = amount * 0.011; symbol = "€"; break;
            case "JPY": convertedAmount = amount * 1.76; symbol = "¥"; break;
        }
        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Currency Conversion Result</title>");
        out.println("<style>");
        out.println("body { margin:0; font-family: 'Poppins', sans-serif; background: linear-gradient(135deg, #141E30, #243B55); color:white; display:flex; align-items:center; justify-content:center; height:100vh; overflow:hidden; }");
        out.println(".card { background: rgba(255,255,255,0.1); padding:40px; border-radius:20px; text-align:center; box-shadow:0 8px 20px rgba(0,0,0,0.3); width:350px; }");
        out.println("h2 { color:#00ffae; margin-bottom:15px; }");
        out.println(".result { font-size:20px; margin-top:10px; }");
        out.println("a { color:#00ffae; text-decoration:none; font-weight:bold; }");
        out.println("a:hover { text-decoration:underline; }");
        out.println(".money { position: fixed; top:-50px; font-size:30px; animation: fall linear infinite; opacity:0.8; }");
        out.println("@keyframes fall { 0%{ transform: translateY(0) rotate(0deg); opacity:1; } 100%{ transform: translateY(110vh) rotate(360deg); opacity:0; } }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        for (int i = 0; i < 20; i++) {
            int left = (int) (Math.random() * 100);
            int duration = 5 + (int) (Math.random() * 5);
            int delay = (int) (Math.random() * 5);
            String moneyChar = (i % 2 == 0) ? "$" : "💸";
            out.println("<div class='money' style='left:" + left + "%; animation-duration:" + duration + "s; animation-delay:" + delay + "s;'>" + moneyChar + "</div>");
        }

        out.println("<div class='card'>");
        out.println("<h2>Currency Conversion Result</h2>");
        out.println("<p class='result'>" + amount + " INR = " + symbol + String.format("%.2f", convertedAmount) + " " + currency + "</p>");
        out.println("<br><a href='index.html'>← Convert Again</a>");
        out.println("</div>");

        out.println("</body></html>");
    }
}

