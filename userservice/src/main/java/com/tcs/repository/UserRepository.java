package com.tcs.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
