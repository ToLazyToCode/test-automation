-- ============================
-- Drop existing tables safely
-- ============================
DROP TABLE IF EXISTS user_matrix CASCADE;
DROP TABLE IF EXISTS accounts CASCADE;
DROP TABLE IF EXISTS users CASCADE;
DROP TABLE IF EXISTS options CASCADE;
DROP TABLE IF EXISTS questions CASCADE;
DROP TABLE IF EXISTS lessons CASCADE;
DROP TABLE IF EXISTS grades CASCADE;
DROP TABLE IF EXISTS subjects CASCADE;
DROP TABLE IF EXISTS levels CASCADE;
DROP TABLE IF EXISTS exams CASCADE;
DROP TABLE IF EXISTS matrixes CASCADE;
DROP TABLE IF EXISTS question_types CASCADE;

-- ============================
-- Base-independent entities
-- ============================

CREATE TABLE subjects (
                          id SERIAL PRIMARY KEY,
                          version INT,
                          created_at TIMESTAMP DEFAULT now(),
                          updated_at TIMESTAMP,
                          subject_name VARCHAR(255) NOT NULL,
                          subject_code VARCHAR(255) NOT NULL
);

CREATE TABLE grades (
                        id SERIAL PRIMARY KEY,
                        version INT,
                        created_at TIMESTAMP DEFAULT now(),
                        updated_at TIMESTAMP,
                        subject_id INT,
                        grade_level INT NOT NULL,
                        grade_name VARCHAR(255) NOT NULL,
                        description TEXT
);

CREATE TABLE lessons (
                         id SERIAL PRIMARY KEY,
                         version INT,
                         created_at TIMESTAMP DEFAULT now(),
                         updated_at TIMESTAMP,
                         grade_id INT,
                         title VARCHAR(255) NOT NULL,
                         content TEXT NOT NULL,
                         lesson_order INT NOT NULL
);

CREATE TABLE levels (
                        id SERIAL PRIMARY KEY,
                        version INT,
                        created_at TIMESTAMP DEFAULT now(),
                        updated_at TIMESTAMP,
                        name VARCHAR(255) NOT NULL,
                        score INT NOT NULL,
                        description TEXT
);

CREATE TABLE exams (
                       id SERIAL PRIMARY KEY,
                       version INT,
                       created_at TIMESTAMP DEFAULT now(),
                       updated_at TIMESTAMP,
                       name VARCHAR(255) NOT NULL,
                       description TEXT,
                       duration INT NOT NULL,
                       total_marks NUMERIC(10,2),
                       passing_marks NUMERIC(10,2) NOT NULL,
                       start_date TIMESTAMP,
                       status VARCHAR(50)
);

CREATE TABLE matrixes (
                          id SERIAL PRIMARY KEY,
                          version INT,
                          created_at TIMESTAMP DEFAULT now(),
                          updated_at TIMESTAMP,
                          exam_id INT,
                          name VARCHAR(255) NOT NULL,
                          description TEXT,
                          total_questions INT
);

CREATE TABLE question_types (
                                id SERIAL PRIMARY KEY,
                                version INT,
                                created_at TIMESTAMP DEFAULT now(),
                                updated_at TIMESTAMP,
                                name VARCHAR(255) NOT NULL,
                                description TEXT
);

CREATE TABLE questions (
                           id SERIAL PRIMARY KEY,
                           version INT,
                           created_at TIMESTAMP DEFAULT now(),
                           updated_at TIMESTAMP,
                           lesson_id INT,
                           question_type_id INT,
                           level_id INT,
                           text TEXT NOT NULL,
                           correct_answer TEXT NOT NULL,
                           marks NUMERIC(10,2) NOT NULL,
                           explanation TEXT
);

CREATE TABLE options (
                         id SERIAL PRIMARY KEY,
                         version INT,
                         created_at TIMESTAMP DEFAULT now(),
                         updated_at TIMESTAMP,
                         question_id INT,
                         text TEXT NOT NULL,
                         is_correct BOOLEAN NOT NULL,
                         option_order INT NOT NULL
);

-- ============================
-- Users and Accounts
-- ============================

CREATE TABLE accounts (
                          id SERIAL PRIMARY KEY,
                          version INT,
                          created_at TIMESTAMP DEFAULT now(),
                          updated_at TIMESTAMP,
                          username VARCHAR(255) NOT NULL,
                          password VARCHAR(255) NOT NULL,
                          status VARCHAR(50) NOT NULL,
                          user_id INT UNIQUE
);

CREATE TABLE users (
                       id SERIAL PRIMARY KEY,
                       version INT,
                       created_at TIMESTAMP DEFAULT now(),
                       updated_at TIMESTAMP,
                       first_name VARCHAR(255) NOT NULL,
                       last_name VARCHAR(255) NOT NULL,
                       email VARCHAR(255) UNIQUE NOT NULL,
                       role VARCHAR(50) NOT NULL,
                       phone_number VARCHAR(50),
                       address TEXT,
                       account_id INT UNIQUE,
                       status VARCHAR(50)
);

CREATE TABLE user_matrix (
                             id SERIAL PRIMARY KEY,
                             version INT,
                             created_at TIMESTAMP DEFAULT now(),
                             updated_at TIMESTAMP,
                             user_id INT,
                             matrix_id INT,
                             role VARCHAR(50),
                             assigned_date TIMESTAMP
);

-- ============================
-- Foreign Keys
-- ============================

ALTER TABLE grades
    ADD CONSTRAINT fk_grades_subject FOREIGN KEY (subject_id) REFERENCES subjects(id);

ALTER TABLE lessons
    ADD CONSTRAINT fk_lessons_grade FOREIGN KEY (grade_id) REFERENCES grades(id);

ALTER TABLE matrixes
    ADD CONSTRAINT fk_matrix_exam FOREIGN KEY (exam_id) REFERENCES exams(id);

ALTER TABLE questions
    ADD CONSTRAINT fk_questions_lesson FOREIGN KEY (lesson_id) REFERENCES lessons(id),
    ADD CONSTRAINT fk_questions_type FOREIGN KEY (question_type_id) REFERENCES question_types(id),
    ADD CONSTRAINT fk_questions_level FOREIGN KEY (level_id) REFERENCES levels(id);

ALTER TABLE options
    ADD CONSTRAINT fk_options_question FOREIGN KEY (question_id) REFERENCES questions(id);

ALTER TABLE accounts
    ADD CONSTRAINT fk_accounts_user FOREIGN KEY (user_id) REFERENCES users(id);

ALTER TABLE users
    ADD CONSTRAINT fk_users_account FOREIGN KEY (account_id) REFERENCES accounts(id);

ALTER TABLE user_matrix
    ADD CONSTRAINT fk_user_matrix_user FOREIGN KEY (user_id) REFERENCES users(id),
    ADD CONSTRAINT fk_user_matrix_matrix FOREIGN KEY (matrix_id) REFERENCES matrixes(id);
