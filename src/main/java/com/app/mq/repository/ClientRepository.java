package com.app.mq.repository;

import com.app.mq.domain.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
    boolean existsByRfc(String rfc);
}
