package com.delivery.repository;

import com.delivery.entity.AddressClient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AddressClientRepository extends JpaRepository<AddressClient, Integer> {
    List<AddressClient> findByClientPhone(String clientPhone);
}