# CONTEXTO — Quipu Tech Intranet Colegios

> Proyecto de la plataforma para colegios. Pega este archivo al inicio de cada chat (Claude o ChatGPT).
> No hay conexión ni memoria compartida entre las IAs: este archivo y Git son la única fuente de verdad.
> Actualízalo cada vez que tomes una decisión importante.

## Resumen del negocio y stack (del proyecto General)
- Emprendimiento propio de software (Quipu Tech); trabajo solo por ahora.
- Stack: Java 21 + Spring Boot 4.2 (monolito modular), PostgreSQL, JWT, OpenAPI, Docker; Angular + PrimeNG (PWA).
- Principio: simple, reutilizable y de bajo costo.

## 1. El producto
- **Qué es:** Plataforma web SaaS multi-tenant para colegios privados (intranet escolar) que centraliza la gestión académica, administrativa y la comunicación con la comunidad educativa.
- **Primer cliente:** I.E.P. "Inmaculado Corazón de María" (ficha en `clientes/iep-inmaculado-corazon-de-maria/`, fuera de Git).
- **Estrategia:** Construir para el primer colegio pero diseñado como producto para revenderlo a otros colegios (nada de código hecho a medida para un solo colegio; todo configurable).
- **Modelo de cobro:** Implementación + mensualidad. Módulos futuros se venden por separado.

## 2. Stack

| Capa | Decisión | Nota |
|------|----------|------|
| Backend | Java 21 + Spring Boot 4.2, monolito modular | Backend propio. Sakai NG NO trae backend. |
| Base de datos | PostgreSQL | |
| API | REST con OpenAPI (contract-first) | Cliente TypeScript generado con openapi-generator |
| Seguridad | Spring Security + JWT; roles y permisos | Nunca exponer datos de alumnos sin autorización |
| Frontend base | Plantilla **Sakai NG** (PrimeNG) | Plantilla de administración solo frontend |
| Frontend | Angular 21 (standalone + signals) | Estructura por dominio/feature |
| UI | PrimeNG 21 + PrimeIcons | Tema configurable por colegio |
| Estado | Servicios Angular + signals + RxJS | Sin librería de estado extra salvo necesidad demostrada |
| Calidad | ESLint + pruebas de flujos críticos | Se agregan progresivamente |
| Versiones | Git | |

## 3. Estado actual
- Sakai NG ubicado en `frontend/`. Versiones confirmadas en package.json: Angular 21, PrimeNG 21.0.2, @primeuix/themes 2, Tailwind CSS 4.1 + tailwindcss-primeui 0.6, TypeScript 5.9.
- Repositorio Git propio inicializado en `INTRANET-COLEGIOS/` (monorepo, rama `main`), desvinculado de PrimeFaces; los assets del submódulo de Sakai quedaron dentro del repo. `clientes/` excluido por .gitignore. Remoto: github.com/JOSEFLORES123/quipu-intranet-colegios (privado). Primer commit subido.
- `npm audit`: 81 vulnerabilidades. Revisar por severidad y si afectan producción o solo desarrollo; no aplicar `npm audit fix --force` a ciegas.
- Estilos globales confirmados en angular.json: `src/assets/styles.scss` y `src/assets/tailwind.css`. Layout en `src/assets/layout/`; `src/assets/demo/` es solo de demostración.
- Backend: estructura creada en `backend/` — Maven, Spring Boot 4.2.0, Java 21, paquete base `pe.quiputech.intranet`, módulos `auth`, `tenant`, `student` (capas web/application/domain/persistence) y `shared` (config, exception, security). PostgreSQL 17 vía `compose.yaml`, Flyway, JWT con Spring Security OAuth2 Resource Server (Nimbus). Sin código Java aún: Jose lo escribe; Claude diseña y revisa.
- Idioma del código: inglés. Interfaz: español.
- Parte 1 lista: IntranetApplication + SecurityConfig (stateless, CSRF off, 401 vía HttpStatusEntryPoint, /actuator/health público).
- Parte 2 lista: migración V1 con tablas `tenant` y `app_user` (UUID, email único por tenant, roles ADMIN/TEACHER/STAFF/GUARDIAN, password_hash BCrypt).

## 4. Decisiones de arquitectura
| Tema | Decisión | Estado |
|------|----------|--------|
| Arquitectura | Monolito modular | Definido |
| Frontend base | Sakai NG + PrimeNG | Definido |
| Multi-tenant | Un colegio por subdominio (colegio1.tuapp.pe), logo y colores configurables desde BD | Propuesto |
| Estrategia de datos multi-tenant | Columna `tenant_id` en esquema compartido; toda consulta filtra por colegio | Definido |
| Roles | ADMIN, TEACHER, STAFF, GUARDIAN (un rol por usuario en el MVP; ¿alumno?) | Definido para MVP |
| Tailwind | Tailwind 4 vía tailwindcss-primeui (ya incluido en Sakai) | Confirmado |

## 5. Módulos (roadmap)

### MVP (lo mínimo para el primer colegio)
- [ ] Login con JWT y roles
- [ ] Layout Sakai con menú lateral según rol + guards de rutas
- [ ] Gestión de alumnos (CRUD)
- [ ] (Pendiente: confirmar con el colegio qué necesita exactamente)

### Siguientes (módulos vendibles por separado)
- [ ] Docentes, personal administrativo y apoderados
- [ ] Cursos, secciones, matrículas y horarios
- [ ] Asistencia
- [ ] Calificaciones y reportes
- [ ] Comunicados y notificaciones
- [ ] Mensajería interna
- [ ] Documentos y recursos institucionales
- [ ] Matrícula online
- [ ] Pago de pensiones
- [ ] Auditoría de acciones

## 6. Estructura del proyecto
```
INTRANET-COLEGIOS/
├── CONTEXTO-INTRANET-COLEGIOS.md
├── backend/      ← un solo código para todos los colegios (multi-tenant)
├── frontend/     ← Sakai NG; un solo código para todos los colegios
└── clientes/     ← una subcarpeta por colegio (excluida de Git)
```
- Regla: nada de código por colegio. Lo especial se vuelve configuración o módulo activable por colegio.

## 7. Pendientes técnicos
- [x] Ubicar el código de Sakai NG dentro de `frontend/`
- [x] Desvincular del remoto de PrimeFaces e inicializar repositorio propio
- [x] Primer commit y push a repo privado en GitHub (quipu-intranet-colegios)
- [ ] Limpiar las páginas demo de Sakai que no se usarán
- [ ] Confirmar versión de Node y comandos de ejecución
- [ ] Clasificar las vulnerabilidades de `npm audit`
- [ ] Definir tema/colores (estilos globales ya ubicados)
- [ ] Definir matriz de roles y permisos
- [x] Definir estrategia multi-tenant en BD
- [ ] Privacidad: quién accede a qué datos de alumnos y cuánto tiempo se guardan
- [ ] Ambientes, variables de configuración, despliegue y respaldos

## 8. Trabajo con Git y relevo entre IAs
- Ramas cortas con propósito: `feature/login`, `fix/menu`.
- Commits pequeños y descriptivos (Conventional Commits).
- Al pasar trabajo de una IA a otra, compartir:
```text
Rama:
Objetivo:
Archivos:
Validación (comando y resultado):
Pendiente:
```

## 9. Regla de evidencia
Algo es **Definido/confirmado** solo si está respaldado por código, configuración o un comando ejecutado. Lo demás se marca **Propuesto**, **Pendiente** o **Por validar**.

## 10. En qué estoy trabajando ahora
- **Módulo actual:** (completar)
- **Problema / duda actual:** (completar)

## 11. Notas
- En backend asumir nivel senior; en frontend explicar como principiante.
- No incluir datos reales de alumnos, contraseñas ni claves en los chats.
