package Luuloneranger.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "category")
public class Category {
	 @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private String name;
	    private String images; // lưu url hoặc json string

	    @ManyToMany(mappedBy = "categories")
	    private Set<Product> products = new HashSet<>();

	    @ManyToMany(mappedBy = "categories")
	    private Set<AppUser> users = new HashSet<>();

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getImages() {
			return images;
		}

		public void setImages(String images) {
			this.images = images;
		}

		public Set<Product> getProducts() {
			return products;
		}

		public void setProducts(Set<Product> products) {
			this.products = products;
		}

		public Set<AppUser> getUsers() {
			return users;
		}

		public void setUsers(Set<AppUser> users) {
			this.users = users;
		}
}
