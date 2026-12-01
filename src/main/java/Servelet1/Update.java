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
 * Servlet implementation class Update
 */
@WebServlet("/Update")
public class Update extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Update() {
        super();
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
			Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root", "root");
			PreparedStatement pst = con.prepareStatement("UPDATE employee SET emp_name=?, salary=?, designation=? WHERE emp_id=?");
			pst.setString(1,name);
			pst.setDouble(2, sal);
			pst.setString(3, designation);
			pst.setInt(4, id);
			int result=pst.executeUpdate();
		
			pst.close();
			con.close();
			if (result > 0) {
				response.sendRedirect(
						request.getContextPath() + "/index.html?status=updated"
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
