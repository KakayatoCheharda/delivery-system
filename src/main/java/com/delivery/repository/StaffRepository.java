package com.delivery.repository;

import com.delivery.entity.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StaffRepository extends JpaRepository<Staff, String> {
    List<Staff> findByRoleTitle(String roleTitle);
    List<Staff> findByOgcPhone(String ogcPhone);
}