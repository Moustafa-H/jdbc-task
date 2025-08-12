-- Insert Authors
INSERT INTO Author (id, name, email, birthdate) VALUES
                                                    (1, 'Alice Johnson', 'alice@example.com', '1980-03-15'),
                                                    (2, 'Bob Smith', 'bob@example.com', '1975-07-22'),
                                                    (3, 'Carol White', 'carol@example.com', '1990-11-05');

-- Insert Courses
INSERT INTO Course (id, name, description, credit) VALUES
                                                       (1, 'Intro to Programming', 'Learn programming basics using Python.', 3),
                                                       (2, 'Data Structures', 'Deep dive into arrays, stacks, queues and trees.', 4),
                                                       (3, 'Web Development', 'Build modern web applications.', 3),
                                                       (4, 'Databases', 'Understand relational databases and SQL.', 3);

-- Insert Ratings
INSERT INTO Rating (id, number, courseId) VALUES
                                              (1, 3, 1),
                                              (2, 4, 1),
                                              (3, 5, 2),
                                              (4, 3, 2),
                                              (5, 4, 3),
                                              (6, 2, 4),
                                              (7, 2, 4),
                                              (8, 2, 4),
                                              (9, 2, 4),
                                              (10, 4, 4);

-- Insert Assessments
INSERT INTO Assessment (id, content, courseId) VALUES
                                                   (1, 'Final project: Build a small Python app.', 1),
                                                   (2, 'Midterm and final exam.', 2),
                                                   (3, 'Group web app presentation.', 3),
                                                   (4, 'SQL queries and normalization assignment.', 4);

-- Insert CourseAuthor relationships
-- INSERT INTO CourseAuthor (courseId, authorId) VALUES
--                                                   (1, 1),
--                                                   (2, 1),
--                                                   (2, 2),
--                                                   (3, 3),
--                                                   (4, 2),
--                                                   (4, 3);

INSERT INTO Users (username, password, role) VALUES
                                                    ('test', '$2a$12$orKh8NzpqphZEcayQyZ3Z.CLRZQRjoS/WCA.B6IW5kTLPW8.3gm2i', 'USER'),
                                                    ('admin', '$2a$12$orKh8NzpqphZEcayQyZ3Z.CLRZQRjoS/WCA.B6IW5kTLPW8.3gm2i', 'ADMIN');