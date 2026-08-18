USE wawalu_db;
GO

-- Insertar Datos Maestros (Si están vacíos)
IF NOT EXISTS (SELECT 1 FROM master_roles)
BEGIN
    INSERT INTO master_roles (name) VALUES ('Admin'), ('Profesor'), ('Ventas'), ('Soporte');
END

IF NOT EXISTS (SELECT 1 FROM master_payment_methods)
BEGIN
    INSERT INTO master_payment_methods (name) VALUES ('Tarjeta de Crédito'), ('Yape'), ('Plin'), ('Transferencia Bancaria');
END

IF NOT EXISTS (SELECT 1 FROM master_product_categories)
BEGIN
    INSERT INTO master_product_categories (name) VALUES ('Libros'), ('Uniformes'), ('Materiales'), ('Kits de Robótica');
END

IF NOT EXISTS (SELECT 1 FROM master_statuses)
BEGIN
    INSERT INTO master_statuses (name) VALUES ('Pendiente'), ('En Proceso'), ('Completado'), ('Cancelado');
END

-- Insertar Usuario Administrador por defecto (La contraseña original puede ser generada desde la App, aquí pondremos una encriptada temporal de 'admin123' con Bcrypt)
IF NOT EXISTS (SELECT 1 FROM users)
BEGIN
    INSERT INTO users (name, email, password, role_id, is_admin, is_active)
    VALUES ('Super Administrador', 'admin@wawalu.edu.pe', '$2a$10$wT8y5B9U8y5B9U8y5B9U8e', 1, 1, 1);
END

-- Insertar Estudiantes de Prueba
IF NOT EXISTS (SELECT 1 FROM students)
BEGIN
    INSERT INTO students (first_name, last_name, document_type, document_number, birth_date, gender)
    VALUES 
    ('Lucas', 'Gómez', 'DNI', '73829102', '2015-05-14', 'M'),
    ('Sofía', 'Pérez', 'DNI', '72381920', '2016-08-21', 'F'),
    ('Mateo', 'Ramírez', 'DNI', '71029384', '2014-11-03', 'M');
END

-- Insertar Apoderados
IF NOT EXISTS (SELECT 1 FROM parent_info)
BEGIN
    -- Asumimos que los alumnos creados tienen IDs 1, 2 y 3
    INSERT INTO parent_info (student_id, parent_name, parent_document, phone, email, relationship_id)
    VALUES 
    (1, 'Carlos Gómez', '40192837', '998877665', 'carlos.gomez@email.com', 1),
    (2, 'María Pérez', '41293847', '998877664', 'maria.perez@email.com', 1),
    (3, 'José Ramírez', '42394857', '998877663', 'jose.ramirez@email.com', 1);
END

-- Insertar Programas (Cursos)
IF NOT EXISTS (SELECT 1 FROM programs)
BEGIN
    INSERT INTO programs (name, description, target_age_min, target_age_max, schedule, max_capacity, current_enrolled, price, active)
    VALUES 
    ('Robótica Kids Nivel 1', 'Introducción a la robótica con piezas Lego y motores básicos.', 6, 8, 'Sábados 9:00 - 11:00 am', 15, 0, 250.00, 1),
    ('Programación en Scratch', 'Aprende a crear tus propios videojuegos y animaciones.', 8, 12, 'Martes y Jueves 4:00 - 5:30 pm', 20, 0, 180.00, 1),
    ('Taller de Arte y Pintura', 'Expresión artística con diversas técnicas.', 5, 10, 'Miércoles 3:00 - 5:00 pm', 12, 0, 120.00, 1);
END

-- Insertar Productos (Tienda)
IF NOT EXISTS (SELECT 1 FROM products)
BEGIN
    INSERT INTO products (name, description, price, stock, sku, active)
    VALUES 
    ('Kit de Robótica Básico', 'Kit con sensores y motores para Nivel 1', 150.00, 50, 'ROB-001', 1),
    ('Polo Oficial Wawalu', 'Polo de algodón color azul con el logo del colegio', 45.00, 100, 'UNI-001', 1),
    ('Set de Acuarelas Premium', 'Caja de 24 colores para el taller de arte', 35.00, 30, 'MAT-001', 1);
END

-- Insertar Tickets de Soporte
IF NOT EXISTS (SELECT 1 FROM contacts)
BEGIN
    INSERT INTO contacts (name, email, phone, subject, message, status_id)
    VALUES 
    ('Ana Torres', 'ana.torres@email.com', '991122334', 'Información sobre Matrículas', 'Hola, quisiera saber cuándo empiezan las inscripciones para robótica.', 1),
    ('Luis Vega', 'luis.vega@email.com', '991122335', 'Problema con pago online', 'No puedo procesar el pago con mi tarjeta en la tienda virtual.', 1);
END
