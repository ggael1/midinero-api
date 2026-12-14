USE MiDinero;

-- =====================================================
-- Datos de prueba MiDinero
-- Todos los usuarios de prueba tienen la contrasena: Prueba1234
-- (el valor guardado es un hash BCrypt real, asi que SI sirven para el login)
-- Ejecutar una sola vez, despues de schema.sql
-- =====================================================

-- 1. Usuarios de prueba
INSERT INTO usuarios (nombre, email, passsword) VALUES
('Dulce Gonzalez',    'dulce.prueba@correo.com',    '$2b$10$W987IozGlWuTbBII7VU9OuIEz/X5syVYBZQ06oUqY3GQs9qbsEmL.'),
('Danahy Gonzalez',   'danahy.prueba@correo.com',   '$2b$10$W987IozGlWuTbBII7VU9OuIEz/X5syVYBZQ06oUqY3GQs9qbsEmL.'),
('Yarethzy Gonzalez', 'yarethzy.prueba@correo.com', '$2b$10$W987IozGlWuTbBII7VU9OuIEz/X5syVYBZQ06oUqY3GQs9qbsEmL.'),
('Valeria Lopez',     'valeria.prueba@correo.com',  '$2b$10$W987IozGlWuTbBII7VU9OuIEz/X5syVYBZQ06oUqY3GQs9qbsEmL.');

-- 2. Ids que se buscan por nombre (asi no dependen del orden en que se crearon)
SET @u1 = (SELECT id_usuarios FROM usuarios WHERE email = 'dulce.prueba@correo.com');

SET @sueldo        = (SELECT id_categoria FROM Categorias WHERE id_usuarios IS NULL AND nombre = 'Sueldo'          LIMIT 1);
SET @comida        = (SELECT id_categoria FROM Categorias WHERE id_usuarios IS NULL AND nombre = 'Comida'          LIMIT 1);
SET @transporte    = (SELECT id_categoria FROM Categorias WHERE id_usuarios IS NULL AND nombre = 'Transporte'      LIMIT 1);
SET @entretenim    = (SELECT id_categoria FROM Categorias WHERE id_usuarios IS NULL AND nombre = 'Entretenimiento' LIMIT 1);
SET @servicios     = (SELECT id_categoria FROM Categorias WHERE id_usuarios IS NULL AND nombre = 'Servicios'       LIMIT 1);

-- 3. Categoria personalizada para el usuario 1
INSERT INTO Categorias (id_usuarios, nombre, tipo) VALUES
(@u1, 'Café y snacks', 'GASTO');
SET @cafe = LAST_INSERT_ID();

-- 4. Presupuestos de diciembre de 2026 para el usuario 1
INSERT INTO Presupuestos (id_usuarios, id_categoria, anio, mes, monto_limite) VALUES
(@u1, @entretenim, 2026, 12, 1200.00),
(@u1, @transporte, 2026, 12, 1000.00),
(@u1, @cafe,       2026, 12,  500.00),
(@u1, @comida,     2026, 12, 2500.00);

-- 5. Movimientos de diciembre de 2026 para el usuario 1
INSERT INTO Movimientos (id_usuarios, id_categoria, tipo, monto, descripcion, fecha) VALUES
(@u1, @sueldo,     'INGRESO', 9500.00, 'Quincena diciembre',    '2026-12-01'),
(@u1, @servicios,  'GASTO',   1100.00, 'Internet y luz',        '2026-12-02'),
(@u1, @transporte, 'GASTO',    420.00, 'Camiones y traslados',  '2026-12-03'),
(@u1, @comida,     'GASTO',     65.00, 'Comida rápida',         '2026-12-04'),
(@u1, @cafe,       'GASTO',     45.00, 'Café de la tarde',      '2026-12-05'),
(@u1, @cafe,       'GASTO',     35.00, 'Galletas y snack',      '2026-12-06'),
(@u1, @entretenim, 'GASTO',    550.00, 'Salida con amigos',     '2026-12-08');

-- 6. Verificacion
SELECT m.fecha, c.nombre AS categoria, m.tipo, m.monto, m.descripcion
FROM Movimientos m
JOIN Categorias c ON c.id_categoria = m.id_categoria
WHERE m.id_usuarios = @u1
ORDER BY m.fecha;
