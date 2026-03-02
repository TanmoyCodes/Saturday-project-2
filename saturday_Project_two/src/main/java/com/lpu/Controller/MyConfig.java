
package com.lpu.Controller;

import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import com.sun.jdi.connect.spi.Connection;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

@ComponentScan(basePackages = "com.lpu")
@Configuration
public class MyConfig {
	
	@Bean
	public EntityManagerFactory entityManagerFactory()
	{
		return Persistence.createEntityManagerFactory("dev");
	}
	
	@Bean
	public java.sql.Connection getCon() {
		
		Connection con = null;
		try {
			con =  DriverManager.getConnection("jdbc:mysql://localhost:3306/Saturday_Project", "root", "TanmoyPass4");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return con;
	}
}
