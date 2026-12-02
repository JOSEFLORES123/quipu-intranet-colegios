package pe.quiputech.intranet.auth.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.quiputech.intranet.auth.domain.AppUser;
import pe.quiputech.intranet.auth.domain.Role;

import java.util.Optional;
import java.util.UUID;

public interface AppUserRepository extends JpaRepository<AppUser, UUID> {
    Optional<AppUser> findByTenantIdAndEmail(UUID tenantId, String email);

    Role Role(Role role);
}
