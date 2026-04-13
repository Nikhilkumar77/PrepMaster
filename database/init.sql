-- Database initialization script for Interview Tracker
-- This script is optional - Hibernate will create tables automatically
-- Use this if you want to manually set up the database

-- Create database (run as postgres superuser)
-- CREATE DATABASE interview_tracker;

-- Connect to the database
-- \c interview_tracker

-- Create ENUM type for difficulty (PostgreSQL specific)
-- Note: Hibernate will create this automatically, but you can create it manually if needed
DO $$ BEGIN
    CREATE TYPE difficulty AS ENUM ('EASY', 'MEDIUM', 'HARD');
EXCEPTION
    WHEN duplicate_object THEN null;
END $$;

-- Create users table
CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Create question_logs table
CREATE TABLE IF NOT EXISTS question_logs (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    question VARCHAR(500) NOT NULL,
    answer TEXT,
    category VARCHAR(255) NOT NULL,
    difficulty VARCHAR(10) NOT NULL,
    times_reviewed INTEGER DEFAULT 0,
    times_correct INTEGER DEFAULT 0,
    last_reviewed TIMESTAMP,
    next_review TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    interval_days INTEGER DEFAULT 1,
    ease_factor DOUBLE PRECISION DEFAULT 2.5,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Create indexes for better query performance
CREATE INDEX IF NOT EXISTS idx_question_logs_user_id ON question_logs(user_id);
CREATE INDEX IF NOT EXISTS idx_question_logs_category ON question_logs(category);
CREATE INDEX IF NOT EXISTS idx_question_logs_difficulty ON question_logs(difficulty);
CREATE INDEX IF NOT EXISTS idx_question_logs_next_review ON question_logs(next_review);
CREATE INDEX IF NOT EXISTS idx_users_username ON users(username);
CREATE INDEX IF NOT EXISTS idx_users_email ON users(email);

-- Sample data (optional)
-- Uncomment below to insert sample questions for testing

/*
-- Insert a sample user (password is 'password123' hashed with BCrypt)
INSERT INTO users (username, email, password, created_at) 
VALUES (
    'demo_user', 
    'demo@example.com', 
    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
    CURRENT_TIMESTAMP
) ON CONFLICT (username) DO NOTHING;

-- Insert sample questions
INSERT INTO question_logs (
    user_id, question, answer, category, difficulty, next_review
) VALUES
(
    (SELECT id FROM users WHERE username = 'demo_user'),
    'What is the difference between == and .equals() in Java?',
    '== compares object references (memory addresses), while .equals() compares object content. For primitives, == compares values. For objects, .equals() can be overridden to define custom equality logic.',
    'Java',
    'EASY',
    CURRENT_TIMESTAMP
),
(
    (SELECT id FROM users WHERE username = 'demo_user'),
    'Explain the difference between HashMap and ConcurrentHashMap',
    'HashMap is not thread-safe and allows null keys/values. ConcurrentHashMap is thread-safe, uses segmented locking for better concurrency, and doesn''t allow null keys or values. ConcurrentHashMap is preferred for multi-threaded environments.',
    'Java',
    'MEDIUM',
    CURRENT_TIMESTAMP
),
(
    (SELECT id FROM users WHERE username = 'demo_user'),
    'What is the difference between INNER JOIN and LEFT JOIN?',
    'INNER JOIN returns only rows with matching values in both tables. LEFT JOIN returns all rows from the left table and matching rows from the right table, with NULL values where no match exists.',
    'SQL',
    'EASY',
    CURRENT_TIMESTAMP
),
(
    (SELECT id FROM users WHERE username = 'demo_user'),
    'Explain event delegation in JavaScript',
    'Event delegation is a technique where you attach a single event listener to a parent element instead of multiple listeners to child elements. The listener uses event bubbling to handle events from child elements, improving performance and handling dynamically added elements.',
    'Frontend',
    'MEDIUM',
    CURRENT_TIMESTAMP
),
(
    (SELECT id FROM users WHERE username = 'demo_user'),
    'Design a URL shortening service like bit.ly',
    'Key components: 1) Hash function to generate short codes 2) Database to map short codes to long URLs 3) Redirection service 4) Analytics tracking. Considerations: collision handling, scalability with sharding, caching frequently accessed URLs, expiration policies, custom aliases.',
    'System Design',
    'HARD',
    CURRENT_TIMESTAMP
);
*/

-- Verify tables
SELECT 
    table_name, 
    table_type 
FROM 
    information_schema.tables 
WHERE 
    table_schema = 'public' 
ORDER BY 
    table_name;

COMMENT ON TABLE users IS 'Stores user account information';
COMMENT ON TABLE question_logs IS 'Stores interview questions with spaced repetition metadata';
COMMENT ON COLUMN question_logs.ease_factor IS 'SuperMemo SM-2 algorithm ease factor (default 2.5)';
COMMENT ON COLUMN question_logs.interval_days IS 'Days until next review (spaced repetition)';
