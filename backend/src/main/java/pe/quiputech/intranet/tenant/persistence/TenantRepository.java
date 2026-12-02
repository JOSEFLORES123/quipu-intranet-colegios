package pe.quiputech.intranet.tenant.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.quiputech.intranet.tenant.domain.Tenant;

import java.util.Optional;
import java.util.UUID;

public interface TenantRepository extends JpaRepository<Tenant, UUID> {
    Optional<Tenant> findByCodeAndActiveTrue(String code);
}
