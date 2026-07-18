package com.dcl;

import java.util.Arrays;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Example;

import com.dcl.product.Product;
import com.dcl.repository.ProductRepository;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context =SpringApplication.run(Application.class, args);
		ProductRepository prepo = context.getBean(ProductRepository.class);
		Product p = new Product ();
//		p.setPid(4);
//		p.setPName("shirt");
//		p.setPrice(599.00);
//		p.setBrand("leves");
//		p.setCategory("t-shirt");
		p.setPName("smart-watch");
		p.setPrice(1000.00);
		p.setBrand("Apple");
		p.setCategory("watch");
//		p.setPName("tv");
//		p.setPrice(20000.00);
		prepo.save(p);
//		Product p1 = new Product(1,"shirt",550.0,"puma","t-shirt");
//		Product p2 = new Product(2,"jeans",950.0,"Leves","pant");
//		Product p3 = new Product(3,"iphone",220550.0,"Apple","mobile");
//		Product p4 = new Product(4,"smart-watch",1550.0,"Apple","watch");
//		Product p5 = new Product(5,"watch",350.0,"noraml","watch");
//		Product p6 = new Product(6,"shirt",550.0);
//		Product p7 = new Product(7,"shirt",550.0);
//		Product p8 = new Product(8,"shirt",550.0);
//		Product p9 = new Product(9,"shirt",550.0);
//		Product p10 = new Product(10,"Pant",899.0);
//		Product p11= new Product(11,"Guchi-Belt",8500.0);
//		prepo.saveAll(Arrays.asList(p4,p5,p6));
		
		
//		to retreival of data
//		Optional<Product> op = prepo.findById(1);
//		Product p = op.orElse(null);
//		System.out.println(p);
		
		
//		to find multiple data from table
//		prepo.findAllById(Arrays.asList(2,3)).forEach(System.out::println);
		
		
//		to find all the information from table 
//		prepo.findAll().forEach(System.out::println);
		
//		to check data is present or not 
//		boolean status=prepo.existsById(8);
//		System.out.println(status);
		
//		to delete the record
//		prepo.deleteById(11);
		
//		filter
//		Product p = new Product();
//		
//		p.setPName("watch");
//		Example<Product> example = Example.of(p);
//		prepo.findAll(example).forEach(System.out::println);
		
		
		
		
	}

}
