package Servelet1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

/**
 * Servlet implementation class Insert
 */
@WebServlet("/Insert")
public class Insert extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public Insert() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		int id=Integer.parseInt(request.getParameter("eid"));
		String name=request.getParameter("ename");
		double sal=Double.parseDouble(request.getParameter("esalary"));
		String designation =request.getParameter("designation");
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root", "*****");
			PreparedStatement pst = con.prepareStatement( "INSERT INTO employee (emp_id, emp_name, salary, designation) VALUES (?, ?, ?, ?)");
			pst.setInt(1, id);
			pst.setString(2,name);
			pst.setDouble(3, sal);
			pst.setString(4, designation);
			int result = pst.executeUpdate();

			pst.close();
			con.close();
			if (result > 0) {
				response.sendRedirect(
						request.getContextPath() + "/index.html?status=inserted"
						);
			} else {
				response.sendRedirect(
						request.getContextPath() + "/index.html?status=failed"
						);
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}

}
