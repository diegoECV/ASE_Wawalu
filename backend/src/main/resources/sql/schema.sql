-- ========================================
-- SCHEMA DE BASE DE DATOS WAWALU (SQL Server / T-SQL)
-- ========================================

-- NOTA: SQL Server no soporta 'CREATE DATABASE IF NOT EXISTS' de forma directa en un script simple.
-- Asumimos que la base de datos se crea a nivel de contenedor o se usa la por defecto.

-- ========================================
-- TABLAS MAESTRAS (Catálogos)
-- ========================================

CREATE TABLE master_roles (
    id INT IDENTITY(1,1) PRIMARY KEY,
    role_name VARCHAR(50) UNIQUE NOT NULL,
    description VARCHAR(255)
);

CREATE TABLE master_relationships (
    id INT IDENTITY(1,1) PRIMARY KEY,
    relationship_name VARCHAR(50) UNIQUE NOT NULL
);

CREATE TABLE master_student_statuses (
    id INT IDENTITY(1,1) PRIMARY KEY,
    status_name VARCHAR(50) UNIQUE NOT NULL
);

CREATE TABLE master_contact_types (
    id INT IDENTITY(1,1) PRIMARY KEY,
    type_name VARCHAR(50) UNIQUE NOT NULL
);

CREATE TABLE master_priorities (
    id INT IDENTITY(1,1) PRIMARY KEY,
    priority_name VARCHAR(50) UNIQUE NOT NULL
);

CREATE TABLE master_statuses (
    id INT IDENTITY(1,1) PRIMARY KEY,
    status_name VARCHAR(50) UNIQUE NOT NULL
);

CREATE TABLE master_product_categories (
    id INT IDENTITY(1,1) PRIMARY KEY,
    category_name VARCHAR(50) UNIQUE NOT NULL
);

CREATE TABLE master_order_statuses (
    id INT IDENTITY(1,1) PRIMARY KEY,
    status_name VARCHAR(50) UNIQUE NOT NULL
);

CREATE TABLE master_payment_methods (
    id INT IDENTITY(1,1) PRIMARY KEY,
    method_name VARCHAR(50) UNIQUE NOT NULL
);

CREATE TABLE master_payment_statuses (
    id INT IDENTITY(1,1) PRIMARY KEY,
    status_name VARCHAR(50) UNIQUE NOT NULL
);

-- ========================================
-- TABLAS TRANSACCIONALES
-- ========================================

CREATE TABLE users (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role_id INT NOT NULL,
    is_admin BIT DEFAULT 0,
    phone VARCHAR(20),
    address NVARCHAR(MAX),
    profile_image VARCHAR(255),
    is_active BIT DEFAULT 1,
    email_verified BIT DEFAULT 0,
    verification_token VARCHAR(255),
    last_login DATETIME NULL,
    reset_token VARCHAR(255),
    reset_token_expires DATETIME NULL,
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME DEFAULT GETDATE(),
    CONSTRAINT FK_users_role FOREIGN KEY (role_id) REFERENCES master_roles(id)
);
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_role ON users(role_id);
CREATE INDEX idx_users_active ON users(is_active);

CREATE TABLE programs (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description NVARCHAR(MAX),
    age_range VARCHAR(50),
    capacity INT DEFAULT 20,
    price DECIMAL(10,2) DEFAULT 0.00,
    duration_months INT DEFAULT 12,
    schedule VARCHAR(100),
    requirements NVARCHAR(MAX),
    active BIT DEFAULT 1,
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME DEFAULT GETDATE()
);
CREATE INDEX idx_programs_active ON programs(active);

CREATE TABLE parent_info (
    id INT IDENTITY(1,1) PRIMARY KEY,
    user_id INT NOT NULL,
    dni VARCHAR(8) NOT NULL,
    occupation VARCHAR(100),
    workplace VARCHAR(200),
    relationship_id INT NOT NULL,
    emergency_contact VARCHAR(100),
    emergency_phone VARCHAR(20),
    notes NVARCHAR(MAX),
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME DEFAULT GETDATE(),
    CONSTRAINT FK_parent_info_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT FK_parent_info_rel FOREIGN KEY (relationship_id) REFERENCES master_relationships(id),
    CONSTRAINT UQ_parent_info_user_dni UNIQUE (user_id, dni)
);
CREATE INDEX idx_parent_info_dni ON parent_info(dni);

CREATE TABLE students (
    id INT IDENTITY(1,1) PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    birth_date DATE NOT NULL,
    guardian_id INT,
    program_id INT,
    student_code VARCHAR(20) UNIQUE,
    blood_type VARCHAR(5),
    quantity INT NOT NULL DEFAULT 1,
    selected_size VARCHAR(10),
    selected_color VARCHAR(30),
    price_at_add DECIMAL(10,2) DEFAULT 0.00,
    emergency_phone VARCHAR(20),
    photo VARCHAR(255),
    birth_certificate VARCHAR(255),
    medical_certificate VARCHAR(255),
    status_id INT,
    enrollment_date DATE,
    graduation_date DATE NULL,
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME DEFAULT GETDATE(),
    CONSTRAINT FK_students_guardian FOREIGN KEY (guardian_id) REFERENCES users(id) ON DELETE SET NULL,
    CONSTRAINT FK_students_program FOREIGN KEY (program_id) REFERENCES programs(id) ON DELETE SET NULL,
    CONSTRAINT FK_students_status FOREIGN KEY (status_id) REFERENCES master_student_statuses(id)
);
CREATE INDEX idx_students_guardian ON students(guardian_id);
CREATE INDEX idx_students_program ON students(program_id);
CREATE INDEX idx_students_status ON students(status_id);

CREATE TABLE contacts (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    subject VARCHAR(200),
    message NVARCHAR(MAX) NOT NULL,
    type_id INT,
    priority_id INT,
    status_id INT,
    assigned_to INT NULL,
    response NVARCHAR(MAX),
    responded_at DATETIME NULL,
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME DEFAULT GETDATE(),
    CONSTRAINT FK_contacts_type FOREIGN KEY (type_id) REFERENCES master_contact_types(id),
    CONSTRAINT FK_contacts_priority FOREIGN KEY (priority_id) REFERENCES master_priorities(id),
    CONSTRAINT FK_contacts_status FOREIGN KEY (status_id) REFERENCES master_statuses(id),
    CONSTRAINT FK_contacts_assigned FOREIGN KEY (assigned_to) REFERENCES users(id) ON DELETE SET NULL
);

CREATE TABLE enrollments (
    id INT IDENTITY(1,1) PRIMARY KEY,
    student_id INT NOT NULL,
    program_id INT NOT NULL,
    academic_year INT NOT NULL,
    status_id INT NOT NULL,
    enrollment_date DATE,
    approval_date DATE NULL,
    rejection_reason NVARCHAR(MAX) NULL,
    monthly_fee DECIMAL(10,2),
    discount_percentage DECIMAL(5,2) DEFAULT 0.00,
    notes NVARCHAR(MAX),
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME DEFAULT GETDATE(),
    CONSTRAINT FK_enrollments_student FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    CONSTRAINT FK_enrollments_program FOREIGN KEY (program_id) REFERENCES programs(id),
    CONSTRAINT FK_enrollments_status FOREIGN KEY (status_id) REFERENCES master_statuses(id),
    CONSTRAINT UQ_enrollments_student_program_year UNIQUE (student_id, program_id, academic_year)
);

CREATE TABLE products (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description NVARCHAR(MAX),
    price DECIMAL(10,2) NOT NULL,
    cost_price DECIMAL(10,2) DEFAULT 0.00,
    stock INT NOT NULL DEFAULT 0,
    min_stock INT DEFAULT 5,
    category_id INT NOT NULL,
    subcategory VARCHAR(50),
    talla VARCHAR(10),
    color VARCHAR(30),
    brand VARCHAR(50),
    sku VARCHAR(50) UNIQUE,
    image_url VARCHAR(255),
    gallery_images NVARCHAR(MAX), -- JSON string representation
    weight DECIMAL(8,2),
    dimensions VARCHAR(50),
    active BIT DEFAULT 1,
    featured BIT DEFAULT 0,
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME DEFAULT GETDATE(),
    CONSTRAINT FK_products_category FOREIGN KEY (category_id) REFERENCES master_product_categories(id)
);
CREATE INDEX idx_products_category ON products(category_id);
CREATE INDEX idx_products_active ON products(active);

CREATE TABLE orders (
    id INT IDENTITY(1,1) PRIMARY KEY,
    order_number VARCHAR(20) UNIQUE NOT NULL,
    user_id INT NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    tax_amount DECIMAL(10,2) DEFAULT 0.00,
    shipping_amount DECIMAL(10,2) DEFAULT 0.00,
    discount_amount DECIMAL(10,2) DEFAULT 0.00,
    total_amount DECIMAL(10,2) NOT NULL,
    status_id INT NOT NULL,
    payment_method_id INT NULL,
    payment_status_id INT NOT NULL,
    shipping_address NVARCHAR(MAX),
    billing_address NVARCHAR(MAX),
    tracking_number VARCHAR(100),
    delivery_date DATE NULL,
    notes NVARCHAR(MAX),
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME DEFAULT GETDATE(),
    CONSTRAINT FK_orders_user FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT FK_orders_status FOREIGN KEY (status_id) REFERENCES master_order_statuses(id),
    CONSTRAINT FK_orders_paymethod FOREIGN KEY (payment_method_id) REFERENCES master_payment_methods(id),
    CONSTRAINT FK_orders_paystatus FOREIGN KEY (payment_status_id) REFERENCES master_payment_statuses(id)
);

CREATE TABLE order_details (
    id INT IDENTITY(1,1) PRIMARY KEY,
    order_id INT NOT NULL,
    product_id INT NOT NULL,
    product_name VARCHAR(100) NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    total_price DECIMAL(10,2) NOT NULL,
    selected_size VARCHAR(10),
    selected_color VARCHAR(30),
    created_at DATETIME DEFAULT GETDATE(),
    CONSTRAINT FK_order_details_order FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE,
    CONSTRAINT FK_order_details_product FOREIGN KEY (product_id) REFERENCES products(id)
);
