package com.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String dPath = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/school";
		String user = "root";
		String password = "Vamsi@7032";
		String SQL = "select * from student where username = ? and password = ?";
		
		try {
			Class.forName(dPath);
			con = DriverManager.getConnection(url,user,password);
			ps = con.prepareStatement(SQL);
			System.out.println("Enter username and password");
			String username = scan.next();
			String pwd = scan.next();
			ps.setString(1, username);
			ps.setString(2, pwd);
			rs = ps.executeQuery();
				if(rs.next()) {
					System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4) +" "+ rs.getInt(5));
				}
				else {
					//InvalidCredentialsException ice = new InvalidCredentialsException();
					System.out.println("Invalid credentials give me correct rollno and password");
					
				}
		} catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			try {
				if(con != null) con.close();
				if(ps != null) con.close();
				if(rs != null) con.close();
				
			}
			catch (Exception e) {
				e.printStackTrace();
			}
		}

	}

}
