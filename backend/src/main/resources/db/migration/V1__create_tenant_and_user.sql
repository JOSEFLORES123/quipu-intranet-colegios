-- Colegios (tenants)
CREATE TABLE tenant (
                        id             UUID         PRIMARY KEY DEFAULT gen_random_uuid(),
                        code           VARCHAR(50)  NOT NULL UNIQUE,      -- subdominio: colegio1.tuapp.pe
                        name           VARCHAR(150) NOT NULL,
                        primary_color  VARCHAR(7),                        -- ej. #1E40AF
                        logo_url       VARCHAR(500),
                        active         BOOLEAN      NOT NULL DEFAULT TRUE,
                        created_at     TIMESTAMPTZ  NOT NULL DEFAULT now()
);

-- Usuarios del sistema (un rol por usuario en el MVP)
CREATE TABLE app_user (
                          id             UUID         PRIMARY KEY DEFAULT gen_random_uuid(),
                          tenant_id      UUID         NOT NULL REFERENCES tenant(id),
                          email          VARCHAR(150) NOT NULL,
                          password_hash  VARCHAR(100) NOT NULL,
                          full_name      VARCHAR(150) NOT NULL,
                          role           VARCHAR(20)  NOT NULL
                              CHECK (role IN ('ADMIN', 'TEACHER', 'STAFF', 'GUARDIAN')),
                          active         BOOLEAN      NOT NULL DEFAULT TRUE,
                          created_at     TIMESTAMPTZ  NOT NULL DEFAULT now(),
                          CONSTRAINT uk_app_user_tenant_email UNIQUE (tenant_id, email)
);

CREATE INDEX idx_app_user_tenant ON app_user (tenant_id);