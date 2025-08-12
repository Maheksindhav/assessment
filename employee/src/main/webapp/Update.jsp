<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<%
String empid = request.getParameter("empid");
emp s = empdao.singleid(Integer.parseInt(empid));
%>
<body>
	<form action="update">
		<%@page import="employee.emp,employee.empdao,java.util.*"%>
		<input type="hidden" name="empid" value="<%=s.getEmpid()%>">
		<table border="1" align="center"
			style="background: linear-gradient(160deg, #89D8E3, #CD899E, #F9D3C0, #CFE0F8, #CD899E, #9B70A0, #101E42); height: auto; width: 390px; margin: 60px auto;">
			<tr align="center">
				<th colspan="2">Edit form</th>
			</tr>

			<tr>
				<td>Enter First Name:</td>
				<td align=center><input type="text" required name="fname"
					value="<%=s.getFname()%>" /></td>
			</tr>
			<tr>
				<td>Enter Last Name:</td>

				<td align=center><input type="text" required name="lname"
					value="<%=s.getLname()%>" /></td>
			</tr>
			<tr>
				<td>Enter Email:</td>

				<td align=center><input type="email" required name="email"
					value="<%=s.getEmail()%>" /></td>
			</tr>
			<tr>
				<td>Enter Number:</td>

				<td align=center><input type="text" required name="number"
					value="<%=s.getNumber()%>" /></td>
			</tr>
			<tr>
				<td>Enter Address:</td>

				<td align=center><input type="text" required name="address"
					value="<%=s.getAddress()%>" /></td>
			</tr>
			<tr>
				<td>Enter Gender:</td>

				<td align=center><input type="radio" name="gender"
					value="Male"<%="Male".equals(s.getGender()) ? "checked" : ""%> />Male
					<input type="radio" name="gender" value="Female"<%="Female".equals(s.getGender()) ? "checked" : ""%>/>Female
					<input type="radio" name="gender" value="Other"<%="Other".equals(s.getGender()) ? "checked" : ""%>/>Other</td>
			</tr>
			<tr>
				<td>Enter Password:</td>

				<td align=center><input type="password" required
					name="password" value="<%=s.getPassword()%>" /></td>
			</tr>
			<tr>
				<td>Enter Confirm Password:</td>

				<td align=center><input type="password" required
					name="cpassword" value="<%=s.getPassword()%>" /></td>
			</tr>
			<tr>
				<td align=center colspan="2"><input type="submit"
					value="Registrated" style="background: green; color: white" /> <input
					type="reset" value="Cancel" style="background: gray; color: white" /></td>
			</tr>
		</table>
	</form>
</body>
</html>