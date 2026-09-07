import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;

public class FlightSearchServlet extends HttpServlet {
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String from = request.getParameter("from");
        String to = request.getParameter("to");
        String date = request.getParameter("date");

        // Placeholder for search logic
        out.println("<h2>Results for flights from " + from + " to " + to + " on " + date + "</h2>");
        out.println("<p>No available flights. Please check the information and try again.</p>");
    }
}
