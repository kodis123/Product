package com.ProductService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ProductDao.ProductDao;
import com.ProductEntity.ProductEntity;
@Service
public class ProductService {
@Autowired
ProductDao pd;
public String Postobj( List<ProductEntity> e) {
	return pd.Postobj(e);
}
public List<ProductEntity> get() {
	return pd.get();
}
}
