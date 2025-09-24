package Luuloneranger.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.data.domain.Sort;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.transaction.annotation.Transactional;

import Luuloneranger.Repository.CategoryRepository;
import Luuloneranger.Repository.ProductRepository;
import Luuloneranger.Repository.UserRepository;
import Luuloneranger.entity.AppUser;
import Luuloneranger.entity.Category;
import Luuloneranger.entity.Product;
import Luuloneranger.graphql.CategoryInput;
import Luuloneranger.graphql.ProductInput;
import Luuloneranger.graphql.UserInput;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class GraphQLController {

  private final ProductRepository productRepo;
  private final CategoryRepository categoryRepo;
  private final UserRepository userRepo;

  public GraphQLController(ProductRepository productRepo,
                           CategoryRepository categoryRepo,
                           UserRepository userRepo) {
    this.productRepo = productRepo;
    this.categoryRepo = categoryRepo;
    this.userRepo = userRepo;
  }

  // Query: price tăng dần
  @QueryMapping
  public List<Product> productsSortedByPrice() {
    return productRepo.findAll(Sort.by(Sort.Direction.ASC, "price"));
  }

  // Query: products theo category
  @QueryMapping
  public List<Product> productsByCategory(@Argument Long categoryId) {
    return productRepo.findByCategoryId(categoryId);
  }

  @QueryMapping
  public Product productById(@Argument Long id) {
    return productRepo.findById(id).orElse(null);
  }

  @QueryMapping
  public List<AppUser> users() { return userRepo.findAll(); }

  @QueryMapping
  public List<Category> categories() { return categoryRepo.findAll(); }

  // === Mutations (CRUD) ===
  @MutationMapping
  @Transactional
  public AppUser createUser(@Argument UserInput input) {
    AppUser u = new AppUser();
    u.setFullname(input.getFullname());
    u.setEmail(input.getEmail());
    // NOTE: store hashed password in production
    u.setPassword(input.getPassword());
    u.setPhone(input.getPhone());
    if (input.getCategoryIds() != null) {
      input.getCategoryIds().forEach(cid -> {
        categoryRepo.findById(cid).ifPresent(c -> u.getCategories().add(c));
      });
    }
    return userRepo.save(u);
  }

  @MutationMapping
  @Transactional
  public Boolean deleteUser(@Argument Long id) {
    if (!userRepo.existsById(id)) return false;
    userRepo.deleteById(id);
    return true;
  }

  // createCategory
  @MutationMapping
  @Transactional
  public Category createCategory(@Argument CategoryInput input) {
    Category c = new Category();
    c.setName(input.getName());
    c.setImages(input.getImages());
    return categoryRepo.save(c);
  }

  @MutationMapping
  @Transactional
  public Product createProduct(@Argument ProductInput input) {
    Product p = new Product();
    p.setTitle(input.getTitle());
    p.setQuantity(input.getQuantity());
    p.setDescription(input.getDescription());
    p.setPrice(input.getPrice());
    if (input.getOwnerId() != null) {
      userRepo.findById(input.getOwnerId()).ifPresent(p::setOwner);
    }
    if (input.getCategoryIds() != null) {
      input.getCategoryIds().forEach(cid -> {
        categoryRepo.findById(cid).ifPresent(c -> p.getCategories().add(c));
      });
    }
    return productRepo.save(p);
  }

  
}
