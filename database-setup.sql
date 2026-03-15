-- ============================================================
-- KDU Student Management System — PostgreSQL Setup Script
-- Run this in psql or pgAdmin before starting the application
-- ============================================================

-- Step 1: Create the database
CREATE DATABASE kdu_sms;

-- Step 2: Connect to the database (run this in psql: \c kdu_sms)
-- In pgAdmin, just switch to kdu_sms database and run the rest below

-- Step 3: The application will auto-create tables via Hibernate (ddl-auto=update)
-- But you can optionally run this to pre-create them:

-- Students table
CREATE TABLE IF NOT EXISTS students (
    id BIGSERIAL PRIMARY KEY,
    student_number VARCHAR(20) UNIQUE NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    nic VARCHAR(20) UNIQUE NOT NULL,
    phone VARCHAR(20),
    address TEXT,
    date_of_birth DATE,
    gender VARCHAR(10),
    status VARCHAR(20) DEFAULT 'ACTIVE',
    enrolled_date DATE,
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP,
    current_course_id BIGINT
);

-- Courses table
CREATE TABLE IF NOT EXISTS courses (
    id BIGSERIAL PRIMARY KEY,
    course_code VARCHAR(20) UNIQUE NOT NULL,
    course_name VARCHAR(200) NOT NULL,
    description TEXT,
    faculty VARCHAR(150),
    department VARCHAR(150),
    credits INTEGER,
    duration_years INTEGER,
    status VARCHAR(20) DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP
);

-- Course history table
CREATE TABLE IF NOT EXISTS course_history (
    id BIGSERIAL PRIMARY KEY,
    student_id BIGINT NOT NULL REFERENCES students(id) ON DELETE CASCADE,
    course_id BIGINT NOT NULL REFERENCES courses(id),
    enrolled_date DATE,
    completion_date DATE,
    status VARCHAR(30) DEFAULT 'ENROLLED',
    remarks TEXT,
    recorded_at TIMESTAMP DEFAULT NOW()
);

-- Audit logs table
CREATE TABLE IF NOT EXISTS audit_logs (
    id BIGSERIAL PRIMARY KEY,
    entity_type VARCHAR(50),
    entity_id BIGINT,
    action VARCHAR(30),
    description TEXT,
    performed_by VARCHAR(100) DEFAULT 'SYSTEM',
    performed_at TIMESTAMP DEFAULT NOW(),
    old_value TEXT,
    new_value TEXT
);

-- Foreign key from students to courses
ALTER TABLE students
    ADD CONSTRAINT fk_student_course
    FOREIGN KEY (current_course_id) REFERENCES courses(id)
    ON DELETE SET NULL;

-- ============================================================
-- Sample Data (Optional - run after tables are created)
-- ============================================================

-- Insert sample courses
INSERT INTO courses (course_code, course_name, faculty, department, credits, duration_years, status)
VALUES
    ('BSC-CS', 'Bachelor of Science in Computer Science', 'Faculty of Technology', 'Department of Computing', 120, 4, 'ACTIVE'),
    ('BSC-ENG', 'Bachelor of Engineering', 'Faculty of Engineering', 'Department of Electrical Engineering', 130, 4, 'ACTIVE'),
    ('MBA', 'Master of Business Administration', 'Faculty of Management', 'Department of Business', 60, 2, 'ACTIVE'),
    ('BSC-DEF', 'Bachelor of Defence Studies', 'Faculty of Defence Studies', 'Department of Military Science', 120, 4, 'ACTIVE')
ON CONFLICT (course_code) DO NOTHING;

-- Verify
SELECT 'Database setup complete!' AS status;
SELECT * FROM courses;
