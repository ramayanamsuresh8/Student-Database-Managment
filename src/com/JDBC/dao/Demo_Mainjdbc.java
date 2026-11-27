package com.JDBC.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.JDBC.utility.DB_Connection;
import com.JDBC.model.Students;

public class Demo_Mainjdbc implements Demo_mainjdbcExample {
	@Override
	public void insert(Students s) {
		try {
			DB_Connection db = new DB_Connection();
			Connection con = db.getConnection();
			PreparedStatement ps = con.prepareStatement("insert into student1(sname,marks) Values(?,?)");
			ps.setString(1, s.getSname());
			ps.setInt(2, s.getMarks());

			int n = ps.executeUpdate();
			if (n > 0) {
				System.out.println("1 row affected");
			} else {
				System.out.println("somethong wrong");
			}
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
	}

	public void selectAll() {
		try {
			DB_Connection db = new DB_Connection();
			Connection con = db.getConnection();

			PreparedStatement ps = con.prepareStatement("select * from student1");
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				System.out.println(rs.getInt("reg_no") + rs.getString("sname") + rs.getInt("marks"));
			}
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
	}

	public void update() {
		try {
			DB_Connection db = new DB_Connection();
			Connection con = db.getConnection();

			PreparedStatement ps = con.prepareStatement("Update student1 set sname='naga' where sname='nagad'");
			int rs = ps.executeUpdate();
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
	}

	public void delete() {
		try {
			DB_Connection db = new DB_Connection();
			Connection con = db.getConnection();

			PreparedStatement ps = con.prepareStatement("delete from student1 where sname='naga'");
			int rs = ps.executeUpdate();
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
	}

}
