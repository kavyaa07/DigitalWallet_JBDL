package org.gfg.OnBoardingService.repository;

import org.gfg.OnBoardingService.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {
    User findByMobileNo(String mobile);
}
