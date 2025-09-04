package com.ProductDao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.ProductEntity.ProductEntity;
import com.ProductRepository.ProductRepository;

@Repository
public class ProductDao {
	@Autowired
	ProductRepository pr;
	public String Postobj(List<ProductEntity> e) {
		pr.saveAll(e);
		return "Saved Successfully";
	}
	public List<ProductEntity> get() {
		return pr.findAll();
		
	}
	
}
