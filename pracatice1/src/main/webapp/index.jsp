<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="insert" method="post">
		<table border="1" align="center">
			<tr>
				<th colspan="2" align="center">Student Details</th>
			</tr>
			<tr>
				<td>Enter Student Name:</td>
				<td><input type="text" name="sname" id="sname" /></td>
			</tr>

			<tr>
				<td>Enter Email:</td>
				<td><input type="email" name="semail" id="semail" /></td>
			</tr>
			<tr>
				<td>Choose Course:</td>
				<td><select name="course">
						<option value="BCA(160000)">BCA(160000)</option>
						<option value="MCA(250000)">MCA(250000)</option>
						<option value="MSc(200000)">MSc(200000)</option>
				</select></td>
			</tr>
			<tr>
				<td>Enrollment Status:</td>

				<td align=center><input type="radio" name="status" value="Yes" />Yes
					<input type="radio" name="status" value="No" />No </td>
			</tr>
			<tr>
				<td colspan="2" align="center"><input type="submit"
					value="Save" /> <input type="reset" value="Cancel" /></td>
			</tr>


		</table>
	</form>
</body>
</html>

<%@include file="view.jsp"%>