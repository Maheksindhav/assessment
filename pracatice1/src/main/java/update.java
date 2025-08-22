
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import pracatice1.pojo;
import pracatice1.studentduo;

/**
 * Servlet implementation class update
 */
@WebServlet("/update")
public class update extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int sid = Integer.parseInt(request.getParameter("sid"));
		String name = request.getParameter("sname");
		String email = request.getParameter("semail");
		String course = request.getParameter("course");
		String status = request.getParameter("status");

		pojo p = new pojo();
		p.setSid(sid);

		p.setSname(name);
		p.setSemail(email);
		p.setCourse(course);
		p.setStatus(status);

		studentduo.updatedata(p);
		response.sendRedirect("index.jsp");
	}

}
