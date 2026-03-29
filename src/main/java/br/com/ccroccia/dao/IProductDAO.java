package br.com.ccroccia.dao;


import java.util.List;

import br.com.ccroccia.domain.Product;

public interface IProductDAO {
	
	public void insert(Product product);
	
	public Product getById(Long id);
	
	public void delete(Long id);
	
	public void update(Product product);
	
	public List<Product> getAll();
}
