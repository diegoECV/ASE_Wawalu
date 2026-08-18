-- ========================================
-- DATOS INICIALES PARA TABLAS MAESTRAS
-- ========================================

-- Roles
INSERT INTO master_roles (role_name, description) VALUES
('padre', 'Padre de familia'),
('madre', 'Madre de familia'),
('tutor', 'Tutor legal'),
('staff', 'Personal del centro'),
('admin', 'Administrador del sistema');

-- Parentescos
INSERT INTO master_relationships (relationship_name) VALUES
('padre'),
('madre'),
('tutor'),
('abuelo'),
('abuela'),
('otro');

-- Estados de estudiantes
INSERT INTO master_student_statuses (status_name) VALUES
('active'),
('inactive'),
('graduated'),
('transferred');

-- Tipos de contacto
INSERT INTO master_contact_types (type_name) VALUES
('consulta'),
('matricula'),
('queja'),
('sugerencia'),
('otro');

-- Prioridades
INSERT INTO master_priorities (priority_name) VALUES
('baja'),
('media'),
('alta'),
('urgente');

-- Estados generales (contactos, matriculas, etc.)
INSERT INTO master_statuses (status_name) VALUES
('pending'),
('in_progress'),
('contacted'),
('resolved'),
('closed'),
('approved'),
('rejected'),
('cancelled');

-- Categorías de productos
INSERT INTO master_product_categories (category_name) VALUES
('uniformes'),
('utiles'),
('accesorios'),
('libros'),
('materiales');

-- Estados de orden
INSERT INTO master_order_statuses (status_name) VALUES
('pending'),
('confirmed'),
('paid'),
('processing'),
('shipped'),
('delivered'),
('cancelled'),
('refunded');

-- Métodos de pago
INSERT INTO master_payment_methods (method_name) VALUES
('efectivo'),
('tarjeta'),
('transferencia'),
('yape'),
('plin');

-- Estados de pago
INSERT INTO master_payment_statuses (status_name) VALUES
('pending'),
('completed'),
('failed'),
('refunded'),
('cancelled');

-- Insertar un usuario admin de prueba (password: admin123 hasheado asumiendo bcrypt o se cambiará en backend)
INSERT INTO users (name, email, password, role_id, is_admin, is_active)
VALUES ('Admin', 'admin@wawalu.com', '$2b$12$5iLvjfYANMnfS5mYNm/sVuUiHxIcHuFsOBsw3Z84Sq8s2.4Zm7eBq', 5, 1, 1);
