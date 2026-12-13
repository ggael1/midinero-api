CREATE DATABASE IF NOT EXISTS MiDinero
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE MiDinero;

-- -----------------------------------------------------
-- Tabla: usuarios
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS usuarios (
    id_usuarios INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    passsword VARCHAR(225) NOT NULL,
    fecha_registro DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- -----------------------------------------------------
-- Tabla: Categorias (id_usuarios NULL = categoría base del sistema)
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS Categorias (
    id_categoria INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    id_usuarios INT NULL,
    nombre VARCHAR(80) NOT NULL,
    tipo ENUM('INGRESO', 'GASTO') NOT NULL,
    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_categorias_usuario
        FOREIGN KEY (id_usuarios) REFERENCES usuarios (id_usuarios)
        ON DELETE CASCADE
) ENGINE=InnoDB;

-- -----------------------------------------------------
-- Tabla: Movimientos
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS Movimientos (
    id_movimiento INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    id_usuarios INT NOT NULL,
    id_categoria INT UNSIGNED NOT NULL,
    tipo ENUM('INGRESO', 'GASTO') NOT NULL,
    monto DECIMAL(12, 2) NOT NULL,
    descripcion VARCHAR(300) NULL,
    fecha DATE NOT NULL,
    CONSTRAINT chk_movimientos_monto CHECK (monto > 0),
    CONSTRAINT fk_movimientos_usuario
        FOREIGN KEY (id_usuarios) REFERENCES usuarios (id_usuarios)
        ON DELETE CASCADE,
    CONSTRAINT fk_movimientos_categoria
        FOREIGN KEY (id_categoria) REFERENCES Categorias (id_categoria)
        ON DELETE RESTRICT
) ENGINE=InnoDB;

-- -----------------------------------------------------
-- Tabla: Metas_ahorro
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS Metas_ahorro (
    id_meta INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    id_usuarios INT NOT NULL,
    nombre VARCHAR(120) NOT NULL,
    monto_objetivo DECIMAL(12, 2) NOT NULL,
    monto_ahorrado DECIMAL(12, 2) NOT NULL DEFAULT 0.00,
    fecha_limite DATE NULL,
    CONSTRAINT chk_metas_objetivo CHECK (monto_objetivo > 0),
    CONSTRAINT chk_metas_ahorrado CHECK (monto_ahorrado >= 0),
    CONSTRAINT fk_metas_usuario
        FOREIGN KEY (id_usuarios) REFERENCES usuarios (id_usuarios)
        ON DELETE RESTRICT
) ENGINE=InnoDB;

-- -----------------------------------------------------
-- Tabla: Presupuestos por categoría y mes
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS Presupuestos (
    id_presupuesto INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    id_usuarios INT NOT NULL,
    id_categoria INT UNSIGNED NOT NULL,
    anio SMALLINT UNSIGNED NOT NULL,
    mes TINYINT UNSIGNED NOT NULL,
    monto_limite DECIMAL(12, 2) NOT NULL,
    fecha_creacion DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uq_presupuesto (id_usuarios, id_categoria, anio, mes),
    CONSTRAINT chk_presupuesto_mes CHECK (mes BETWEEN 1 AND 12),
    CONSTRAINT chk_presupuesto_monto CHECK (monto_limite > 0),
    CONSTRAINT fk_pres_usuario
        FOREIGN KEY (id_usuarios) REFERENCES usuarios (id_usuarios)
        ON DELETE CASCADE,
    CONSTRAINT fk_pres_categoria
        FOREIGN KEY (id_categoria) REFERENCES Categorias (id_categoria)
        ON DELETE CASCADE
) ENGINE=InnoDB;

-- -----------------------------------------------------
-- Datos base / semilla: Categorías generales del sistema
-- -----------------------------------------------------
INSERT INTO Categorias (id_usuarios, nombre, tipo) VALUES
    (NULL, 'Sueldo', 'INGRESO'),
    (NULL, 'Comida', 'GASTO'),
    (NULL, 'Transporte', 'GASTO'),
    (NULL, 'Entretenimiento', 'GASTO'),
    (NULL, 'Servicios', 'GASTO');