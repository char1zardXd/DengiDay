package com.banckapplication.DengiDay.repo;

import com.banckapplication.DengiDay.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersRepo extends JpaRepository<Users, Long> {
}
