package employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class empdao {

	public static Connection conn() {
		Connection cn = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			System.out.println("db not regi");
		}
		try {
			cn = DriverManager.getConnection("jdbc:mysql://localhost/employee", "root", "");
		} catch (SQLException e) {
			System.out.println("connection not found");
		}
		return cn;
	}

	public static int insert_data(emp e) {
		Connection cn = conn();
		String insert = "insert into empinfo(fname,lname,email,number,address,gender,password) values(?,?,?,?,?,?,?)";
		try {
			PreparedStatement pst = cn.prepareStatement(insert);
			pst.setString(1, e.getFname());
			pst.setString(2, e.getLname());
			pst.setString(3, e.getEmail());
			pst.setString(4, e.getNumber());
			pst.setString(5, e.getAddress());
			pst.setString(6, e.getGender());
			pst.setString(7, e.getPassword());

			int row = pst.executeUpdate();

			if (row > 0) {
				System.out.println(row + "insert successfully...");
			}
		} catch (SQLException e1) {
			System.out.println("data not insert");
		}
		return 0;
	}

	public static List<emp> getalldata() {
		List<emp> l = new ArrayList<emp>();
		Connection cn = conn();
		Statement smt = null;
		try {
			smt = cn.createStatement();

		} catch (Exception e) {
			System.out.println("data not found");
		}

		try {

			ResultSet rs = smt.executeQuery("select *from empinfo");
			while (rs.next()) {
				emp em = new emp();
				em.setEmpid(rs.getInt("empid"));
				em.setFname(rs.getString("fname"));
				em.setLname(rs.getString("lname"));
				em.setEmail(rs.getString("email"));
				em.setNumber(rs.getString("number"));
				em.setAddress(rs.getString("address"));
				em.setGender(rs.getString("gender"));
				em.setPassword(rs.getString("password"));

				l.add(em);
			}
		} catch (Exception e) {
			System.out.println("Resultset not found");
		}
		return l;
	}

	public static int Deletedata(emp e) {
		Connection cn = conn();
		String delete = "delete from empinfo where empid=?";
		try {
			PreparedStatement pst = cn.prepareStatement(delete);
			pst.setInt(1, e.getEmpid());

			int row = pst.executeUpdate();

			if (row > 0) {
				System.out.println(row + "delete successfully...");
			}
		} catch (SQLException e1) {
			System.out.println("data not delete");
		}
		return 0;

	}

	public static emp singleid(int id) {
		Connection cn = conn();
		String single = "select *from empinfo where empid=" + id;
		emp e = null;
		try {
			Statement pst = cn.createStatement();

			ResultSet rs = pst.executeQuery(single);
			while (rs.next()) {
				e = new emp();
				e.setEmpid(rs.getInt("empid"));
				e.setFname(rs.getString("fname"));
				e.setLname(rs.getString("lname"));
				e.setEmail(rs.getString("email"));
				e.setNumber(rs.getString("number"));
				e.setAddress(rs.getString("address"));
				e.setGender(rs.getString("gender"));
				e.setPassword(rs.getString("password"));

			}

		} catch (SQLException e1) {
			System.out.println("data not delete");
		}
		return e;
	}

	public static int update_data(emp e) {
		Connection cn = conn();
		String update = "update empinfo set fname=?,lname=?,email=?,number=?,address=?,gender=?,password=? where empid=?";
		try {
			PreparedStatement pst = cn.prepareStatement(update);
			pst.setString(1, e.getFname());
			pst.setString(2, e.getLname());
			pst.setString(3, e.getEmail());
			pst.setString(4, e.getNumber());
			pst.setString(5, e.getAddress());
			pst.setString(6, e.getGender());
			pst.setString(7, e.getPassword());
			pst.setInt(8,e.getEmpid());

			int row = pst.executeUpdate();

			if (row > 0) {
				System.out.println(row + "update successfully...");
			}
		} catch (SQLException e1) {
			System.out.println("data not update");
		}
		return 0;
	}
}
