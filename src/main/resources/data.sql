ALTER TABLE patient
ADD COLUMN blood_group ENUM('A+', 'A-', 'B+', 'B-', 'AB+', 'AB-', 'O+', 'O-');

INSERT INTO patient (name, birth_date, email, phone, gender, blood_group)
VALUES
('John Doe',     '1990-05-15', 'john.doe@example.com',     '9876543210', 'Male',   'A+'),
('Priya Sharma', '1988-11-02', 'priya.sharma@example.com', '9123456780', 'Female', 'B-'),
('Alex Smith',   '1995-07-23', 'alex.smith@example.com',   '9988776655', 'Male',   'O+'),
('Meera Nair',   '2000-01-10', 'meera.nair@example.com',   '9001122334', 'Female', 'AB+'),
('Ravi Kumar',   '1992-03-30', 'ravi.kumar@example.com',   '9112233445', 'Male',   'O-');

