<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="insertdata">

		<table border="1" align="center"
			style=" background: linear-gradient(160deg,#89D8E3,#CD899E,#F9D3C0,#CFE0F8,#CD899E,#9B70A0,#101E42); 
             height: auto; width: 390px; margin: 60px auto;">
			<tr align="center">
				<th colspan="2">Registration form</th>
			</tr>

			<tr>
				<td>Enter First Name:</td>
				<td align=center><input type="text" required name="fname" /></td>
			</tr>
			<tr>
				<td>Enter Last Name:</td>

				<td align=center><input type="text" required name="lname" /></td>
			</tr>
			<tr>
				<td>Enter Email:</td>

				<td align=center><input type="email" required name="email" /></td>
			</tr>
			<tr>
				<td>Enter Number:</td>

				<td align=center><input type="text" required name="number" /></td>
			</tr>
			<tr>
				<td>Enter Address:</td>

				<td align=center><input type="text" required name="address" /></td>
			</tr>
			<tr>
				<td>Enter Gender:</td>

				<td align=center><input type="radio" name="gender" value="Male" />Male
				<input type="radio" name="gender" value="Female" />Female
				<input type="radio" name="gender" value="Other" />Other
				</td>
			</tr>
			<tr>
				<td>Enter Password:</td>

				<td align=center><input type="password" required name="password" /></td>
			</tr>
			<tr>
				<td>Enter Confirm Password:</td>

				<td align=center><input type="password" required name="cpassword" /></td>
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