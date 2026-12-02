package com.orgexample.springdatajpa.Respository;

import com.orgexample.springdatajpa.Enitites.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {

}
