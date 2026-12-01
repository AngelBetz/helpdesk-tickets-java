-- Help Desk Tickets - Esquema SQL
CREATE TABLE IF NOT EXISTS tickets (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    descripcion TEXT,
    prioridad ENUM('BAJA','MEDIA','ALTA','CRITICA') NOT NULL DEFAULT 'MEDIA',
    categoria ENUM('REDES','HARDWARE','SOFTWARE','CUENTAS','OTRO') NOT NULL DEFAULT 'OTRO',
    estado ENUM('ABIERTO','ASIGNADO','EN_PROCESO','CERRADO') NOT NULL DEFAULT 'ABIERTO',
    asignado_a VARCHAR(100),
    solucion TEXT,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_cierre TIMESTAMP NULL
);

CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(150) UNIQUE,
    rol ENUM('USUARIO','TECNICO','ADMIN') DEFAULT 'USUARIO'
);

-- Datos de ejemplo
INSERT INTO usuarios (nombre, correo, rol) VALUES ('Luis Angel Benitez Guadarrama','luis.angel.05029@gmail.com','TECNICO');
INSERT INTO tickets (titulo, descripcion, prioridad, categoria) VALUES ('Sin internet en oficina','Revisar switch y cableado LAN','ALTA','REDES');
