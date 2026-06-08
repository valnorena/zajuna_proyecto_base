# Mapa del Sitio - Zajuna LMS

## Jerarquía de Navegación

### Nivel 0: Portal Público Externo
- `index.html` (Landing Oficial)
- `programs.html` (Oferta Educativa)
- `faq.html` (Centro de Ayuda / FAQ)
- `terms.html` & `privacy.html` (Legales y Privacidad)

### Nivel 1: Autenticación
- `login.html` (Ingreso)
- `register.html` (Creación de cuenta para aspirantes)
- `forgot-password.html` (Recuperación segura OTP)

### Nivel 2: Plataforma Estudiantil (Dashboard)
- `dashboard.html` (Resumen Principal)
- `courses.html` (Cuadrícula de Programas)
- `calendar.html` (Agenda Institucional)
- `grades.html` (Reporte de Calificaciones)
- `certificates.html` (Descarga de Constancias)
- `enrollment.html` (Gestión de Matrícula SOFIA)
- `support.html` (Mesa de Soporte Tecnológico)
- `profile.html` (Ajustes de Usuario)

### Nivel 3: Gestión Interna de Curso
- `course1.html` / `course2.html` (Gestor individual del programa)
- `announcement.html` (Tablón de anuncios)
- `create_announcement.html` (Editor de comunicados)
- `submit-evidence.html` (Carga de adjuntos y tareas)

---

## Requerimientos Técnicos y Faltantes (Institucional SENA)

El proyecto actual es un **prototipo UI puro**. Dado que el SENA es una entidad nacional con información crítica, para transmutar este diseño a la vida real se necesitará inyectar tecnología backend y accesos restringidos:

1. **Bases de Datos y Arquitectura de Sistemas**
   - Requiere un backend sólido (Servidores/APIs) que provea los datos reales de los aprendices, fichas, instructores y notas. Las interfaces hoy contienen datos estáticos (quemados).

2. **Integración con SOFIA Plus**
   - **SSO (Single Sign-On):** El login debe conectarse al servicio nacional de SOFIA Plus para el cruce de identidades y roles reales. No manejaremos validación de contraseñas de forma aislada.

3. **Manejo de Datos Sensibles (PII) y Legal**
   - Cifrado de alto nivel (JWT/OAuth) para proteger los números de cédula, correos y reportes disciplinarios.
   - Entregables documentales escritos y auditados por el departamento jurídico del SENA para llenar las políticas de `terms.html` y `privacy.html`.

4. **Almacenamiento de Infraestructura (Cloud)**
   - La pantalla de `submit-evidence` requiere la conexión a un bucket de almacenamiento seguro (ej. AWS/Azure) para que los aprendices suban gigabytes en PDFs, Zips o imágenes sin tumbar el sistema.

5. **Dinamicidad (Framework)**
   - Migrar este HTML estático a un framework estructurado moderno (como React, Angular o Vue) para que los cursos y las vistas no sean "páginas multiplicadas", sino módulos que se compilan dependiendo del estudiante y base de datos a la que estemos requiriendo en el momento.
