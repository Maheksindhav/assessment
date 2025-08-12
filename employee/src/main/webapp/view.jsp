<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%@page import="employee.empdao,employee.emp,java.util.*"%>
	<table border="1" align="center"
		style="background: linear-gradient(160deg, #89D8E3, #CD899E, #F9D3C0, #CFE0F8, #CD899E, #9B70A0, #101E42); height: auto; width: 390px; margin: 60px auto;">
		<tr>
			<th colspan="10">Employee Information</th>
		</tr>
		<tr>
			<th>Empid</th>
			<th>First_name</th>
			<th>Last_name</th>
			<th>Email</th>
			<th>Number</th>
			<th>Address</th>
			<th>Gender</th>
			<th>Password</th>
			<th>Delete</th>
			<th>Update</th>

		</tr>
		<%
		List<emp> list = empdao.getalldata();
		for (emp s : list) {
		%>
		<tr>
			<td><%=s.getEmpid()%></td>
			<td><%=s.getFname()%></td>
			<td><%=s.getLname()%></td>
			<td><%=s.getEmail()%></td>
			<td><%=s.getNumber()%></td>
			<td><%=s.getAddress()%></td>
			<td><%=s.getGender()%></td>
			<td><%=s.getPassword()%></td>
			<td><a href="Delete?empid=<%=s.getEmpid()%>" onclick="return confirm('Are you sure Delete Data?')">Delete</a></td>
			<td><a href="Update.jsp?empid=<%=s.getEmpid()%>">Update</a></td>


		</tr>
		<%
		}
		%>
	</table>
</body>
</html>