package com.adip.fido2.repository;

import com.adip.fido2.model.FidoKey;
import com.adip.fido2.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FidoKeyRepository extends JpaRepository<FidoKey, Long> {
    List<FidoKey> findAllByUsuario(Usuario usuario);
}
