package com.example.jsonview.Repository;

import com.example.jsonview.Model.User;
import org.springframework.data.repository.ListCrudRepository;

public interface UserRepository extends ListCrudRepository<User,Long> {
}
