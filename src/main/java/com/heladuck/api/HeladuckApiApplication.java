package com.heladuck.api;

import com.heladuck.api.product.Category;
import com.heladuck.api.product.Product;
import com.heladuck.api.product.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class HeladuckApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(HeladuckApiApplication.class, args);
	}
//    @Bean
//	CommandLineRunner test(ProductRepository repo){
//        return args -> {
//			repo.save(new Product("Mango Ice Cream", Category.ICE_CREAM, new BigDecimal("45.00"), 20));
//			repo.save(new Product("Lime PopSicle", Category.POPSICLE, new BigDecimal("25.00"), 3));
//			System.out.println("Search 'mango': " + repo.findByNameContainingIgnoreCase("mango").size());
//            System.out.println("Low stock: " + repo.findByStockLessThan(5).size());
//		};
//	}
}
