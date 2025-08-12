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
 * Servlet implementation class update
 */
@WebServlet("/update")
public class update extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String fname = request.getParameter("fname");
		String lname = request.getParameter("lname");
		String email = request.getParameter("email");
		String number = request.getParameter("number");
		String address = request.getParameter("address");
		String gender = request.getParameter("gender");
		String password = request.getParameter("password");
		String cpassword = request.getParameter("cpassword");
		int id = Integer.parseInt(request.getParameter("empid"));

		if (password.equals(cpassword)) {

			emp em = new emp();
			em.setFname(fname);
			em.setLname(lname);
			em.setEmail(email);
			em.setNumber(number);
			em.setAddress(address);
			em.setGender(gender);
			em.setPassword(password);
			em.setEmpid(id);

			empdao.update_data(em);
			response.sendRedirect("view.jsp");
		} else {

		}

	}

}
