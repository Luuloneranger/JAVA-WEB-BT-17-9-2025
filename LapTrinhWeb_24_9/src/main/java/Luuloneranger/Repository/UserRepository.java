package Luuloneranger.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Luuloneranger.entity.AppUser;
import graphql.com.google.common.base.Optional;

public interface UserRepository extends JpaRepository<AppUser, Long> { 
    Optional<AppUser> findByEmail(String email);
}
