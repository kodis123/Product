package com.ProductController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ProductEntity.ProductEntity;
import com.ProductService.ProductService;
@RestController
@RequestMapping(value="/Pro/api")
public class ProductController {
	@Autowired
	ProductService ps;
	@PostMapping(value="/PostVal")
	public String Postobj(@RequestBody List<ProductEntity> e) {
		return ps.Postobj(e);
	}
	@GetMapping(value="GetVal")
	public List<ProductEntity> get() {
		return ps.get();
	}
	
}
