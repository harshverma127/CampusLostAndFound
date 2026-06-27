package com.harsh.campuslostfound.repository;

import com.harsh.campuslostfound.entity.User;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);

    @Query("select u.name, count(i.id) from User u left join Item i on i.owner = u group by u.id, u.name order by count(i.id) desc")
    List<Object[]> mostActiveUsers(Pageable pageable);
}
