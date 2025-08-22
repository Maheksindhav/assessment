<%@page import="pracatice1.pojo"%>
<%@page import="pracatice1.studentduo,java.util.*"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<body>
	<%
	List<pojo> list = studentduo.alldata();
	request.setAttribute("list", list);
	%>

	<table border="1" align="center" style="margin-top: 20px;">
		<tr>
			<th colspan="7" align="center">Display Student Data</th>
		</tr>
		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>Email</th>
			<th>Course</th>
			<th>Enrollment Status</th>
			<th>Delete</th>
			<th>Edit</th>
		</tr>
		<c:forEach items="${list}" var="u">
			<tr>
				<td>${u.getSid()}</td>
				<td>${u.getSname()}</td>
				<td>${u.getSemail()}</td>
				<td>${u.getCourse()}</td>
				<td>${u.getStatus()}</td>
				

				<td><a href="delete?sid=${u.getSid()}">Delete</a></td>
				<td><a href="update.jsp?sid=${u.getSid()}">Update</a></td>
			</tr>
		</c:forEach>



	</table>


</body>
</html>