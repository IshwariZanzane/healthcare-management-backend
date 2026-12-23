ALTER TABLE doctors
    ADD COLUMN gender VARCHAR(10),
    ADD COLUMN license_number VARCHAR(50),
    ADD COLUMN experience INT DEFAULT 0,
    ADD COLUMN consultation_fee NUMERIC(10,2) DEFAULT 0.00,
    ADD COLUMN status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    ADD COLUMN created_at TIMESTAMP DEFAULT now(),
    ADD COLUMN updated_at TIMESTAMP;

CREATE TABLE leave_details (
    leave_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    doctor_id BIGINT REFERENCES doctors(doctor_id) NOT NULL,
    leave_date DATE NOT NULL,
    UNIQUE(doctor_id, leave_date)
);
