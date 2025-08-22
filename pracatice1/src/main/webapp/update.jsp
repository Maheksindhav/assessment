<%@page import="pracatice1.studentduo,pracatice1.pojo"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<%
String id = request.getParameter("sid");
System.out.print(id);
pojo u = studentduo.singlerecord(Integer.parseInt(id));
%>
<body>
	<form action="update" >
		<input type="hidden" name="sid" value="<%=u.getSid()%>" />
		<table border="1" align="center">

			<tr>
				<th colspan="2" align="center">Student Details</th>

			</tr>
			<tr>
				<td>Enter Student Name:</td>
				<td><input type="text" name="sname" id="sname"
					value="<%=u.getSname()%>" /></td>
			</tr>

			<tr>
				<td>Enter Email:</td>
				<td><input type="email" name="semail" id="semail"
					value="<%=u.getSemail()%>" /></td>
			</tr>

			<tr>
				<td>Choose Course:</td>
				<td><select name="course">
						<option value="BCA(160000)"
							<%="BCA(160000)".equals(u.getCourse()) ? "selected" : ""%>>BCA(160000)</option>
						<option value="MCA(250000)"
							<%="MCA(250000)".equals(u.getCourse()) ? "selected" : ""%>>MCA(250000)</option>
						<option value="MSc(200000)"
							<%="MSc(200000)".equals(u.getCourse()) ? "selected" : ""%>>MSc(200000)</option>
				</select></td>
			</tr>
			<tr>
				<td>Enrollment Status:</td>

				<td align=center><input type="radio" name="status" value="Yes"
					<%="Yes".equals(u.getStatus()) ? "checked" : ""%> />Yes <input
					type="radio" name="status" value="No"
					<%="No".equals(u.getStatus()) ? "checked" : ""%> />No</td>
			</tr>
			<tr>
				<td colspan="2" align="center"><input type="submit"
					value="Edit" /> <input type="reset" value="Cancel" /></td>
			</tr>

		</table>
	</form>
</body>
</html>