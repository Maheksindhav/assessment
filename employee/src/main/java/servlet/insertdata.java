package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import employee.emp;
import employee.empdao;

/**
 * Servlet implementation class insertdata
 */
@WebServlet("/insertdata")
public class insertdata extends HttpServlet {
	

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		String fname=request.getParameter("fname");
		String lname=request.getParameter("lname");
		String email=request.getParameter("email");
		String number=request.getParameter("number");
		String address=request.getParameter("address");
		String gender=request.getParameter("gender");	
		String password=request.getParameter("password");
		String cpassword=request.getParameter("cpassword");
//		System.out.println(fname+lname+email+number+gender+password+cpassword);
		if(password.equals(cpassword)) {
			emp e=new emp();
			e.setFname(fname);
			e.setLname(lname);
			e.setEmail(email);
			e.setNumber(number);
			e.setAddress(address);
			e.setGender(gender);
			e.setPassword(password);
			empdao.insert_data(e);
			response.sendRedirect("view.jsp");
		}
		else {
			
		}
		
		System.out.println("done");
		
		
	}

	

}
