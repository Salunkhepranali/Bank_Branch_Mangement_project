package org.techhub.config;
import java.util.*;

import com.mysql.cj.protocol.Resultset;
import java.sql.*;
import java.io.*;
import java.sql.Connection;



public class DBInitialize 
{
	protected Connection conn;
	protected PreparedStatement stmt;
	protected ResultSet rs;
	
	private FileInputStream fin;
	
	public DBInitialize()
	{
		try
		{
			File f=new File("");
			
			String rootPath=f.getAbsolutePath()+"\\src\\main\\resources\\db.properties";
			
			FileInputStream fin=new FileInputStream(rootPath);
			
			Properties p=new Properties();
			
			p.load(fin);
			
			String username=p.getProperty("username");
			String password=p.getProperty("password");
			String url=p.getProperty("url");
			String driverClass=p.getProperty("driver");
			
			System.out.println(username);
			
			Class.forName(driverClass);
			
		
			
			conn=DriverManager.getConnection(url,username,password);
			
			if(conn!=null)
			{
				System.out.println("database is connected");
			}
			else
			{
				System.out.println("database is not connected");
			}
		}
		catch(Exception ex)
		{
			System.out.println("Error is :"+ex);
		}
	}

	public static void main (String args[])
	{
		new DBInitialize();
	}
}
