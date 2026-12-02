package pe.quiputech.intranet.shared.config;

import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import pe.quiputech.intranet.auth.domain.AppUser;
import pe.quiputech.intranet.auth.domain.Role;
import pe.quiputech.intranet.auth.persistence.AppUserRepository;
import pe.quiputech.intranet.tenant.domain.Tenant;
import pe.quiputech.intranet.tenant.persistence.TenantRepository;

/*
* crea un colegio y un admin de prueba, solo en desarrollo
* */
@Component
@Profile("dev")
public class DevDataSeeder implements CommandLineRunner {

    private final TenantRepository tenantRepository;
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public DevDataSeeder(TenantRepository tenantRepository, AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        this.tenantRepository = tenantRepository;
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    @Transactional
    public void run(String... args) throws Exception {

        if (tenantRepository.findByCodeAndActiveTrue("demo").isPresent()) {
            return;
        }

        Tenant demo = tenantRepository.save(
                new Tenant("demo", "Demo Colegio","#1E40AF"));
        appUserRepository.save(
                new AppUser(
                        demo.getId(),
                        "admin@demo.pe",
                        passwordEncoder.encode("Admin123!"),
                        "Administrador Demo",
                        Role.ADMIN
                        ));
    }
}
