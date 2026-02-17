package com.adip.fido2.repository;

import com.adip.fido2.model.Authenticator;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AuthenticatorRepository extends JpaRepository<Authenticator, Long> {
    Optional<Authenticator> findByUsername(String username);
}
