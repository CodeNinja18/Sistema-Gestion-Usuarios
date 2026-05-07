-- ============================================
--  SISTEMA DE GESTIÓN DE USUARIOS
--  Base de datos: login_system
-- ============================================

-- Eliminar base de datos si existe
DROP DATABASE IF EXISTS login_system;

-- Crear base de datos
CREATE DATABASE login_system;

-- Usar la base de datos
USE login_system;

-- ============================================
-- TABLA: usuarios
-- ============================================

CREATE TABLE usuarios (

    id INT PRIMARY KEY AUTO_INCREMENT,
    
    nombre VARCHAR(100) NOT NULL,
    
    correo VARCHAR(100) NOT NULL UNIQUE,
    
    clave VARCHAR(100) NOT NULL,
    
    rol VARCHAR(20) NOT NULL

);

-- ============================================
-- REGISTROS INICIALES
-- ============================================

INSERT INTO usuarios(nombre, correo, clave, rol)
VALUES

('Admin Principal', 'admin@gmail.com', '1234', 'ADMIN'),

('Juan Perez', 'juan@gmail.com', '123', 'USER'),

('Maria Lopez', 'maria@gmail.com', '456', 'USER'),

('Carlos Ruiz', 'carlos@gmail.com', 'admin123', 'ADMIN');

-- ============================================
-- MOSTRAR USUARIOS
-- ============================================

SELECT * FROM usuarios;