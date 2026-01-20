package com.marcioviniciuss.springcurso.repositories;

import com.marcioviniciuss.springcurso.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
