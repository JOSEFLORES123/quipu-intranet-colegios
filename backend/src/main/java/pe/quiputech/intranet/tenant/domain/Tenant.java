package pe.quiputech.intranet.tenant.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "tenant")
public class Tenant {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, length = 50)
    private String code;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(name = "primary_color", length = 7)
    private String primaryColor;

    @Column(name = "logo_url", length = 500)
    private String logoUrl;

    @Column(nullable = false)
    private boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected Tenant() {
        // requerido por JPA
    }

    public Tenant(String code, String name, String primaryColor) {
        this.code = code;
        this.name = name;
        this.primaryColor = primaryColor;
    }

    public UUID getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getPrimaryColor() { return primaryColor; }
    public String getLogoUrl() { return logoUrl; }
    public boolean isActive() { return active; }
    public Instant getCreatedAt() { return createdAt; }

}
