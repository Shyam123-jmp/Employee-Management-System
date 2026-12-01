package Servelet1;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Retrive
 */
@WebServlet("/Retrive")
public class Retrive extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Retrive() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>View Employees</title>");
        out.println("<style>");
        out.println("body{font-family:Arial;background:#f4f7f6;padding:30px;}");
        out.println("h2{text-align:center;color:#20a77e;}");
        out.println("table{width:90%;margin:30px auto;border-collapse:collapse;background:white;}");
        out.println("th,td{padding:14px;border:1px solid #ddd;text-align:center;}");
        out.println("th{background:#20b486;color:white;}");
        out.println("tr:nth-child(even){background:#f2f2f2;}");
        out.println("a{color:#20a77e;text-decoration:none;}");
        out.println("</style></head><body>");

        out.println("<h2>Employee Details</h2>");

        out.println("<table>");
        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Name</th>");
        out.println("<th>Salary</th>");
        out.println("<th>Designation</th>");
        out.println("</tr>");

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/jdbc",
                    "root",
                    "root");

            String query = "SELECT * FROM employee";

            PreparedStatement pst = con.prepareStatement(query);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                out.println("<tr>");

                out.println("<td>" + rs.getInt("emp_id") + "</td>");

                out.println("<td>" + rs.getString("emp_name") + "</td>");

                out.println("<td>" + rs.getDouble("salary") + "</td>");

                out.println("<td>" + rs.getString("designation") + "</td>");

                out.println("</tr>");
            }

            rs.close();
            pst.close();
            con.close();

        } catch (Exception e) {

            out.println("<tr><td colspan='4'>"
                    + e.getMessage() + "</td></tr>");
        }

        out.println("</table>");

        out.println("<center><a href='index.html'>Back to Home</a></center>");

        out.println("</body></html>");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		
	}

}
