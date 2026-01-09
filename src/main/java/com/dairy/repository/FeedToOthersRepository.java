package com.dairy.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dairy.entity.Branch;
import com.dairy.entity.FeedToOthers;

@Repository
public interface FeedToOthersRepository extends JpaRepository<FeedToOthers, Long> {

	List<FeedToOthers> findByBranch(Branch branch);

}
