CREATE TABLE IF NOT EXISTS entrenador (
    id_entrenador VARCHAR(20) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    especialidad VARCHAR(100),
    telefono VARCHAR(30),
    correo VARCHAR(100),
    precio DECIMAL(10,2),
    fecha_disponible DATE
);

CREATE TABLE IF NOT EXISTS socio (
    cedula VARCHAR(20) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100)
);

INSERT IGNORE INTO entrenador VALUES
('E01', 'Carlos Vera', 'Fuerza', '0991112233', 'carlos@gym.ec', 45.00, '2026-12-25'),
('E02', 'Lucia Mena', 'Funcional', '0994445566', 'lucia@gym.ec', 50.00, '2026-12-28');

INSERT IGNORE INTO socio VALUES
('0912345678', 'Mateo Ruiz', 'mateo@correo.ec'),
('0987654321', 'Sofia Paz', 'sofia@correo.ec');
