package com.example.Understanding.mapping;

import com.example.Understanding.mapping.entity.Address;
import com.example.Understanding.mapping.entity.Laptop;
import com.example.Understanding.mapping.entity.Product;
import com.example.Understanding.mapping.entity.Category;
import com.example.Understanding.mapping.entity.Student;
import com.example.Understanding.mapping.repository.CategoryRepository;
import com.example.Understanding.mapping.repository.ProductRepository;
import com.example.Understanding.mapping.repository.StudentRepository;
import lombok.extern.flogger.Flogger;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@SpringBootApplication
public class UnderstandingMappingApplication implements CommandLineRunner {

	@Autowired
	private StudentRepository studentRepository ;
	@Autowired
	private CategoryRepository categoryRepository ;
	@Autowired
	private ProductRepository productRepository ;
	public static void main(String[] args) {
		SpringApplication.run(UnderstandingMappingApplication.class, args);
	}
	@Override
	public void run(String... args){
		Student student = new Student() ;

		student.setStudentName("Ankit Tiwari1");
		student.setAbout("Software Engineer");

//		Laptop laptop = new Laptop() ;
//		laptop.setBrand("HP");
//		laptop.setModelNumber("Presario CQ40");
//		laptop.setStudent(student);
//		student.setLaptop(laptop) ;
//		Student newStudent = studentRepository.save(student) ;
//		log.info("This is the saved student: " + newStudent.getStudentName() ) ;
//		Laptop laptop1 = student.getLaptop() ;
//		log.info("This is the laptop: {}" , laptop1.getModelNumber()) ;

//		Address a1 = new Address() ;
//		a1.setCity("Delhi");
//		a1.setCountry("India");
//		a1.setStreet("98/143");
//		a1.setStudent(student);
//
//		Address a2 = new Address() ;
//		a2.setStreet("421/431");
//		a2.setCity("Gurugram");
//		a2.setCountry("India");
//		a2.setStudent(student);
//
//		List<Address> addressList = new ArrayList<>() ;
//		addressList.add(a1) ;
//		addressList.add(a2) ;
//		student.setAddressList(addressList);
//		Student savedStudent = studentRepository.save(student) ;
//		log.info("student addresses saved : {}" , savedStudent.getStudentName() ) ;
		Product p1 = new Product() ;
		p1.setProductName("Iphone 14 Pro Max");

		Product p2 = new Product() ;
		p2.setProductName("Samsung s23 FE");

		Product p3 = new Product() ;
		p3.setProductName("Samsung TV");

		Category category1 = new Category() ;
		category1.setTitle("Electronics") ;

		Category category2 = new Category() ;
		category2.setTitle("Mobile Phone");

		List<Product> category1Products = category1.getProducts() ;
		category1Products.add(p1) ;
		category1Products.add(p2) ;
		category1Products.add(p3) ;

		List<Product> category2Products = category2.getProducts() ;
		category2Products.add(p1) ;
		category2Products.add(p2) ;

		categoryRepository.save(category1) ;
		categoryRepository.save(category2) ;

		Product product = productRepository.findById(1L).orElseThrow() ;
		System.out.println(product.getCategories().size()) ;


	}

}