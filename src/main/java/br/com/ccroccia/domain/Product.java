package br.com.ccroccia.domain;


import javax.persistence.*;

@Entity
@Table(name="Product")
public class Product {
	
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="prodcut_seq")
	@SequenceGenerator(name="product_seq", sequenceName="sq_product", initialValue=1)
	private Long id;
	
	@Column(name = "Code", length = 10, nullable = false, unique = true)
	private String code;
	
	@Column(name = "Name", length = 50, nullable = false)
	private String nane;
	
	
	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getCode() {
		return code;
	}


	public void setCode(String code) {
		this.code = code;
	}


	public String getNane() {
		return nane;
	}


	public void setNane(String nane) {
		this.nane = nane;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	@Column(name = "description", length = 100, nullable = false)
	private String description;
	


}
