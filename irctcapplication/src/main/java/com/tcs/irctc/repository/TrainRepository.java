package com.tcs.irctc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.irctc.entity.Train;

public interface TrainRepository extends JpaRepository<Train, Long> {

}
