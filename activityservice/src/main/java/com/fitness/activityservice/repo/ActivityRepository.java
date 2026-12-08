package com.fitness.activityservice.repo;

import java.util.List;
import java.util.stream.Stream;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fitness.activityservice.model.Activity;

@Repository
public interface ActivityRepository  extends JpaRepository<Activity, Long>{

	List<Activity> findByUserId(String userId);

	Stream<Activity> findById(String activityId);

}
