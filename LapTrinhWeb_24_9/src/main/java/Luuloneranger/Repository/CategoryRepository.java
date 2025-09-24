package Luuloneranger.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Luuloneranger.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> { }