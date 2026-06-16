INSERT INTO student (name) VALUES
('Amit'),
('Priya'),
('Rahul'),
('Sneha'),
('Vikas'),
('Neha'),
('Rohan'),
('Pooja'),
('Karan'),
('Anjali');

INSERT INTO professor (title) VALUES
('Dr. Sharma'),
('Dr. Mehta'),
('Dr. Iyer'),
('Dr. Khan'),
('Dr. Patel'),
('Dr. Reddy'),
('Dr. Das'),
('Dr. Roy'),
('Dr. Gupta'),
('Dr. Joshi');

INSERT INTO subject (title, professor_id) VALUES
('Mathematics', 1),
('Physics', 2),
('Chemistry', 3),
('Biology', 4),
('Computer Science', 5),
('English', 6),
('History', 7),
('Economics', 8),
('Philosophy', 9),
('Statistics', 10);

INSERT INTO admission_record (fees, student_id) VALUES
(50000, 1),
(45000, 2),
(60000, 3),
(55000, 4),
(47000, 5),
(52000, 6),
(48000, 7),
(51000, 8),
(53000, 9),
(49000, 10);

INSERT INTO professor_student (professor_id, student_id) VALUES
(1, 1),
(1, 2),
(2, 3),
(2, 4),
(3, 5),
(4, 6),
(5, 7),
(6, 8),
(7, 9),
(8, 10);

INSERT INTO student_subject (student_id, subject_id) VALUES
(1, 1),
(2, 2),
(3, 3),
(4, 4),
(5, 5),
(6, 6),
(7, 7),
(8, 8),
(9, 9),
(10, 10);