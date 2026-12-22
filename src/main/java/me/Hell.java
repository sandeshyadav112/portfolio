package me;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/dbms")
public class Hell extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name=req.getParameter("name");
		String mobile=req.getParameter("mobile");
		String gmail=req.getParameter("gmail");
		String business=req.getParameter("business");
		PrintWriter out=resp.getWriter();
		try {
			String url="jdbc:mysql://localhost:3306/hello";
			String user="root";
			String pass="root";
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(url,user,pass);
			String query="insert into portfolio values(?,?,?,?)";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1, name);
			ps.setString(2, mobile);
			ps.setString(3, gmail);
			ps.setString(4, business);
			int i=ps.executeUpdate();
			if(i>0) {
				out.print("You are succseffuly Registered");
			}
			else {
				out.print("User Already Exist");
			}
			
		}
		catch(Exception e) {
			out.print(e);
		}
		
	}

}
