package pracatice1;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class studentduo {

	public static Connection myconnection() {

		Connection cn = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("db not registrated");
		}

		try {
			cn = DriverManager.getConnection("jdbc:mysql://localhost/try", "root", "");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("Connection not found");
		}
		return cn;

	}

	public static int insertdata(pojo s) {
		Connection cn = myconnection();
		String insert = "insert into student(sname,semail,course,status) values(?,?,?,?) ";

		try {
			PreparedStatement ps = cn.prepareStatement(insert);
			ps.setString(1, s.getSname());
			ps.setString(2, s.getSemail());
			ps.setString(3, s.getCourse());
			ps.setString(4, s.getStatus());
			
			int count = ps.executeUpdate();

			if (count > 0)
				System.out.println(count + "insert succefully..");

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("not insert");
		}

		return 0;
	}

	public static int deletedata(pojo s) {
		Connection cn = myconnection();
		String delete = "delete from student where sid=? ";

		try {
			PreparedStatement ps = cn.prepareStatement(delete);

			ps.setInt(1, s.getSid());
			int count = ps.executeUpdate();

			if (count > 0)
				System.out.println(count + "delete succefully..");

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("not delete");
		}
		return 0;
	}

	public static int updatedata(pojo s) {
		Connection cn = myconnection();
		String update = "update student set sname=?,semail=?,course=?,status=? where sid=? ";

		try {
			PreparedStatement ps = cn.prepareStatement(update);
			ps.setString(1, s.getSname());
			ps.setString(2, s.getSemail());
			ps.setString(3,s.getCourse());
			ps.setString(4,s.getStatus());
			ps.setInt(5, s.getSid());
			

			int count = ps.executeUpdate();

			if (count > 0)
				System.out.println(count + "update succefully..");

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("not update");
		}

		return 0;
	}

	public static List<pojo> alldata() {
		List<pojo> al = new ArrayList<pojo>();
		Connection cn = myconnection();
		Statement smt = null;
		try {
			smt = cn.createStatement();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("Statement not found");
		}

		try {
			ResultSet rs = smt.executeQuery("select *from student");

			while (rs.next()) {
				pojo p = new pojo();
				p.setSid(rs.getInt("sid"));
				p.setSname(rs.getString("sname"));
				p.setSemail(rs.getString("semail"));
				p.setCourse(rs.getString("course"));
				p.setStatus(rs.getString("status"));
				al.add(p);
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("resultset not found");
		}

		return al;

	}

	public static pojo singlerecord(int id) {
		Connection cn = myconnection();
		String select = "select *from student where sid=? ";
		PreparedStatement ps = null;
		pojo p = null;

		try {
			ps = cn.prepareStatement(select);
			ps.setInt(1, id);

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("not found data");
		}

		try {
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				p=new pojo();
				p.setSid(rs.getInt("sid"));
				p.setSname(rs.getString("sname"));
				p.setSemail(rs.getString("semail"));
				p.setCourse(rs.getString("course"));
				p.setStatus(rs.getString("status"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			System.out.println("resultset single not found");

		}

		return p;

	}

}
