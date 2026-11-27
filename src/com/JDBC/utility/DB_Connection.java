package com.JDBC.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DB_Connection {
	public Connection con;

	public DB_Connection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/demojdbc1", "root", "7721");
		} catch (Exception e) {
			System.out.print(e.getMessage());
		}
	}

	public Connection getConnection() {
		return con;
	}
}
