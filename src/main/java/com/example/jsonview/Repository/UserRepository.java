package com.example.jsonview.Repository;

import com.example.jsonview.Model.User;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.ListPagingAndSortingRepository;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface UserRepository extends ListPagingAndSortingRepository<User,Long>,ListCrudRepository<User,Long> {
}
