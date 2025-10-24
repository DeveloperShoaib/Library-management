package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.example.demo.entities.Admin;
import com.example.demo.repositories.Adminrepository;

@SpringBootApplication
public class SpringBootappLibrarymanagementApplication implements CommandLineRunner {

	@Autowired
     private Adminrepository adminRepository;
	

	public static void main(String[] args) {
		SpringApplication.run(SpringBootappLibrarymanagementApplication.class, args);
		System.out.println("hello");
	}
	
	 @Override
	    public void run(String... args) throws Exception {
	        if (adminRepository.findByUsername("admin") == null) {
	            Admin admin = new Admin();
	            admin.setUsername("admin");
	            admin.setEmail("admin@gmail.com");
	            admin.setPassword("admin123");
                admin.setRole("ADMIN");
	            adminRepository.save(admin);
	            System.out.println("✅ Default admin created.");
	        } else {
	            System.out.println("ℹ️ Default admin already exists.");
	        }
	 }
}
