-- ------------------------------------------------------------
-- 1. DEPARTMENT
-- ------------------------------------------------------------
INSERT IGNORE INTO department (name, description, is_active) VALUES
('CARDIOLOGY', 'Heart and cardiovascular system', TRUE),
('NEUROLOGY', 'Brain and nervous system', TRUE),
('ORTHOPEDIC', 'Bones, joints and muscles', TRUE),
('GENERAL', 'General medicine and checkups', TRUE),
('ONCOLOGY', 'Cancer treatment', TRUE),
('GYNECOLOGY', 'Women reproductive health', TRUE),
('DERMATOLOGY', 'Skin and hair treatment', TRUE);

-- ------------------------------------------------------------
-- 2. DOCTOR
-- ------------------------------------------------------------
INSERT INTO doctor (full_name, email, phone, doctor_type, specialization, qualification, experience_years, department_id, available, joining_date, salary) VALUES
                                                                                                                                                               ('Dr. Ramesh Mehra',  'ramesh.mehra@hospital.com',  '9876543210', 'GENERAL',    NULL,             'MBBS',        7,  4, TRUE,  '2018-06-01', 85000.00),
                                                                                                                                                               ('Dr. Priya Kapoor',  'priya.kapoor@hospital.com',  '9876543211', 'SPECIALIST', 'Cardiologist',   'MBBS, MD',    8,  1, TRUE,  '2017-03-15', 120000.00),
                                                                                                                                                               ('Dr. Arjun Singh',   'arjun.singh@hospital.com',   '9876543212', 'SPECIALIST', 'Neurologist',    'MBBS, DM',    6,  2, TRUE,  '2019-08-20', 115000.00),
                                                                                                                                                               ('Dr. Sunita Joshi',  'sunita.joshi@hospital.com',  '9876543213', 'SPECIALIST', 'Orthopedician',  'MBBS, MS',    5,  3, TRUE,  '2020-01-10', 110000.00),
                                                                                                                                                               ('Dr. Vikram Rajan',  'vikram.rajan@hospital.com',  '9876543214', 'SPECIALIST', 'Oncologist',     'MBBS, MD',    9,  5, FALSE, '2016-11-05', 130000.00),
                                                                                                                                                               ('Dr. Neha Rao',      'neha.rao@hospital.com',      '9876543215', 'SPECIALIST', 'Gynecologist',   'MBBS, MS',    4,  6, TRUE,  '2021-04-22', 105000.00),
                                                                                                                                                               ('Dr. Karan Shah',    'karan.shah@hospital.com',    '9876543216', 'GENERAL',    NULL,             'MBBS',        3,  4, TRUE,  '2022-07-01', 80000.00),
                                                                                                                                                               ('Dr. Anjali Desai',  'anjali.desai@hospital.com',  '9876543217', 'SPECIALIST', 'Dermatologist',  'MBBS, DVD',   5,  7, TRUE,  '2020-09-14', 100000.00),
                                                                                                                                                               ('Dr. Suresh Pillai', 'suresh.pillai@hospital.com', '9876543218', 'SPECIALIST', 'Orthopedic Surgeon', 'MBBS, MS', 7, 3, TRUE,  '2018-04-10', 118000.00),
                                                                                                                                                               ('Dr. Meena Tiwari',  'meena.tiwari@hospital.com',  '9876543219', 'SPECIALIST', 'Neurologist',    'MBBS, DM',    6,  2, TRUE,  '2019-12-01', 112000.00);

-- ------------------------------------------------------------
-- 3. PATIENT
-- ------------------------------------------------------------
INSERT INTO patient (full_name, email, phone, date_of_birth, gender, blood_group, address, reason, status, assigned_doctor_id) VALUES
                                                                                                                                   ('Ananya Sharma',  'ananya@gmail.com',   '9000000001', '1990-05-12', 'FEMALE', 'B_POSITIVE',  'Mumbai',    'Chest pain',               'ADMITTED',   2),
                                                                                                                                   ('Rahul Verma',    'rahul@gmail.com',    '9000000002', '1965-11-30', 'MALE',   'O_NEGATIVE',  'Delhi',     'Severe headache',          'CRITICAL',   3),
                                                                                                                                   ('Priya Nair',     'priya@gmail.com',    '9000000003', '1997-03-22', 'FEMALE', 'A_POSITIVE',  'Pune',      'Knee pain',                'DISCHARGED', 4),
                                                                                                                                   ('Arjun Patel',    'arjun@gmail.com',    '9000000004', '1980-07-15', 'MALE',   'AB_POSITIVE', 'Ahmedabad', 'Fever and cold',           'OUTPATIENT', 1),
                                                                                                                                   ('Deepa Menon',    'deepa@gmail.com',    '9000000005', '1962-01-08', 'FEMALE', 'A_NEGATIVE',  'Chennai',   'Cancer follow-up',         'ADMITTED',   5),
                                                                                                                                   ('Mohit Gupta',    'mohit@gmail.com',    '9000000006', '1988-09-19', 'MALE',   'B_NEGATIVE',  'Jaipur',    'Skin rash',                'OUTPATIENT', 1),
                                                                                                                                   ('Kavita Reddy',   'kavita@gmail.com',   '9000000007', '1995-06-25', 'FEMALE', 'O_POSITIVE',  'Hyderabad', 'Irregular periods',        'ADMITTED',   6),
                                                                                                                                   ('Arun Kumar',     'arun@gmail.com',     '9000000008', '1973-12-04', 'MALE',   'AB_NEGATIVE', 'Bangalore', 'Back pain',                'OUTPATIENT', 7),
                                                                                                                                   ('Sneha Kulkarni', 'sneha@gmail.com',    '9000000009', '1992-04-18', 'FEMALE', 'A_POSITIVE',  'Nagpur',    'Heart palpitations',       'ADMITTED',   2),
                                                                                                                                   ('Ravi Shankar',   'ravi@gmail.com',     '9000000010', '1958-08-22', 'MALE',   'B_POSITIVE',  'Lucknow',   'Stroke symptoms',          'CRITICAL',   3),
                                                                                                                                   ('Pooja Iyer',     'pooja@gmail.com',    '9000000011', '2000-11-05', 'FEMALE', 'O_POSITIVE',  'Coimbatore','Fracture left leg',        'ADMITTED',   9),
                                                                                                                                   ('Nikhil Jain',    'nikhil@gmail.com',   '9000000012', '1985-02-14', 'MALE',   'AB_POSITIVE', 'Bhopal',    'Diabetes checkup',         'OUTPATIENT', 1),
                                                                                                                                   ('Asha Bhatt',     'asha@gmail.com',     '9000000013', '1970-07-30', 'FEMALE', 'B_NEGATIVE',  'Vadodara',  'Breast cancer screening',  'ADMITTED',   5),
                                                                                                                                   ('Kiran More',     'kiran@gmail.com',    '9000000014', '1995-09-12', 'MALE',   'O_NEGATIVE',  'Surat',     'Acne treatment',           'OUTPATIENT', 7),
                                                                                                                                   ('Lakshmi Nair',   'lakshmi@gmail.com',  '9000000015', '1988-03-27', 'FEMALE', 'A_NEGATIVE',  'Kochi',     'Pregnancy checkup',        'ADMITTED',   6),
                                                                                                                                   ('Sameer Khan',    'sameer@gmail.com',   '9000000016', '1977-12-09', 'MALE',   'B_POSITIVE',  'Indore',    'Spine surgery follow-up',  'ADMITTED',   9),
                                                                                                                                   ('Divya Pillai',   'divya@gmail.com',    '9000000017', '2001-06-15', 'FEMALE', 'O_POSITIVE',  'Trivandrum','Migraine',                 'OUTPATIENT', 10),
                                                                                                                                   ('Harish Sharma',  'harish@gmail.com',   '9000000018', '1963-01-21', 'MALE',   'A_POSITIVE',  'Chandigarh','Cardiac bypass follow-up', 'ADMITTED',   2),
                                                                                                                                   ('Geeta Pandey',   'geeta@gmail.com',    '9000000019', '1980-10-03', 'FEMALE', 'AB_NEGATIVE', 'Patna',     'Thyroid issues',           'OUTPATIENT', 7),
                                                                                                                                   ('Suraj Desai',    'suraj@gmail.com',    '9000000020', '1991-05-28', 'MALE',   'B_NEGATIVE',  'Rajkot',    'Epilepsy treatment',       'CRITICAL',   10);

-- ------------------------------------------------------------
-- 4. INSURANCE
-- ------------------------------------------------------------
INSERT INTO insurance (patient_id, has_insurance, insurance_name, insurance_policy_id, insurance_holder, company_name, amount_covered, valid_from, valid_until) VALUES
                                                                                                                                                                    (1,  TRUE,  'Star Health',   'POL-001', 'Ananya Sharma',  'Star Health Insurance', 500000.00, '2023-01-01', '2026-01-01'),
                                                                                                                                                                    (2,  TRUE,  'HDFC Ergo',     'POL-002', 'Rahul Verma',    'HDFC Ergo Insurance',   300000.00, '2022-06-01', '2025-06-01'),
                                                                                                                                                                    (3,  FALSE, NULL,            NULL,      NULL,              NULL,                          0.00, NULL,         NULL),
                                                                                                                                                                    (4,  TRUE,  'LIC Health',    'POL-003', 'Arjun Patel',    'LIC Health Insurance',  200000.00, '2024-01-01', '2027-01-01'),
                                                                                                                                                                    (5,  TRUE,  'Bajaj Allianz', 'POL-004', 'Deepa Menon',    'Bajaj Allianz',         700000.00, '2021-03-01', '2026-03-01'),
                                                                                                                                                                    (6,  FALSE, NULL,            NULL,      NULL,              NULL,                          0.00, NULL,         NULL),
                                                                                                                                                                    (7,  TRUE,  'New India',     'POL-005', 'Kavita Reddy',   'New India Assurance',   400000.00, '2023-07-01', '2026-07-01'),
                                                                                                                                                                    (8,  FALSE, NULL,            NULL,      NULL,              NULL,                          0.00, NULL,         NULL),
                                                                                                                                                                    (9,  TRUE,  'Star Health',   'POL-006', 'Sneha Kulkarni', 'Star Health Insurance', 450000.00, '2023-03-01', '2026-03-01'),
                                                                                                                                                                    (10, TRUE,  'HDFC Ergo',     'POL-007', 'Ravi Shankar',   'HDFC Ergo Insurance',   600000.00, '2022-01-01', '2025-01-01'),
                                                                                                                                                                    (11, FALSE, NULL,            NULL,      NULL,              NULL,                          0.00, NULL,         NULL),
                                                                                                                                                                    (12, TRUE,  'LIC Health',    'POL-008', 'Nikhil Jain',    'LIC Health Insurance',  150000.00, '2024-06-01', '2027-06-01'),
                                                                                                                                                                    (13, TRUE,  'Bajaj Allianz', 'POL-009', 'Asha Bhatt',     'Bajaj Allianz',         800000.00, '2020-05-01', '2026-05-01'),
                                                                                                                                                                    (14, FALSE, NULL,            NULL,      NULL,              NULL,                          0.00, NULL,         NULL),
                                                                                                                                                                    (15, TRUE,  'New India',     'POL-010', 'Lakshmi Nair',   'New India Assurance',   300000.00, '2023-09-01', '2026-09-01'),
                                                                                                                                                                    (16, TRUE,  'Star Health',   'POL-011', 'Sameer Khan',    'Star Health Insurance', 500000.00, '2022-11-01', '2025-11-01'),
                                                                                                                                                                    (17, FALSE, NULL,            NULL,      NULL,              NULL,                          0.00, NULL,         NULL),
                                                                                                                                                                    (18, TRUE,  'HDFC Ergo',     'POL-012', 'Harish Sharma',  'HDFC Ergo Insurance',   700000.00, '2021-08-01', '2026-08-01'),
                                                                                                                                                                    (19, FALSE, NULL,            NULL,      NULL,              NULL,                          0.00, NULL,         NULL),
                                                                                                                                                                    (20, TRUE,  'Bajaj Allianz', 'POL-013', 'Suraj Desai',    'Bajaj Allianz',         350000.00, '2023-05-01', '2026-05-01');

-- ------------------------------------------------------------
-- 5. BED
-- ------------------------------------------------------------
INSERT INTO bed (bed_number, bed_type, ward, is_occupied) VALUES
                                                              ('ICU-01', 'ICU',     'ICU Ward',     TRUE),
                                                              ('ICU-02', 'ICU',     'ICU Ward',     TRUE),
                                                              ('ICU-03', 'ICU',     'ICU Ward',     TRUE),
                                                              ('GEN-01', 'GENERAL', 'General Ward', TRUE),
                                                              ('GEN-02', 'GENERAL', 'General Ward', TRUE),
                                                              ('GEN-03', 'GENERAL', 'General Ward', TRUE),
                                                              ('GEN-04', 'GENERAL', 'General Ward', FALSE),
                                                              ('DLX-01', 'DELUXE',  'Deluxe Ward',  TRUE),
                                                              ('DLX-02', 'DELUXE',  'Deluxe Ward',  TRUE),
                                                              ('DLX-03', 'DELUXE',  'Deluxe Ward',  FALSE);

-- ------------------------------------------------------------
-- 6. BED ALLOTMENT
-- ------------------------------------------------------------
INSERT INTO bed_allotment (patient_id, bed_id, allotted_on, released_on, is_active) VALUES
                                                                                        (1,  8, '2025-02-01 10:00:00', NULL,                  TRUE),
                                                                                        (2,  1, '2025-02-02 08:00:00', NULL,                  TRUE),
                                                                                        (3,  4, '2025-01-20 09:00:00', '2025-01-28 11:00:00', FALSE),
                                                                                        (5,  2, '2025-02-03 14:00:00', NULL,                  TRUE),
                                                                                        (7,  5, '2025-02-04 11:00:00', NULL,                  TRUE),
                                                                                        (9,  9, '2025-02-05 09:00:00', NULL,                  TRUE),
                                                                                        (10, 3, '2025-02-05 10:00:00', NULL,                  TRUE),
                                                                                        (11, 6, '2025-02-06 08:00:00', NULL,                  TRUE),
                                                                                        (13, 7, '2025-02-06 11:00:00', NULL,                  FALSE),
                                                                                        (15, 10,'2025-02-07 09:00:00', NULL,                  TRUE),
                                                                                        (16, 4, '2025-02-07 14:00:00', NULL,                  TRUE),
                                                                                        (18, 8, '2025-02-08 08:00:00', NULL,                  FALSE),
                                                                                        (20, 1, '2025-02-08 10:00:00', NULL,                  TRUE);

-- ------------------------------------------------------------
-- 7. DIAGNOSIS CENTRE
-- ------------------------------------------------------------
INSERT INTO diagnosis_centre (centre_type, location, contact) VALUES
                                                                  ('MICROBIOLOGY', 'Block A - Ground Floor', '9800000001'),
                                                                  ('X_RAY',        'Block B - Ground Floor', '9800000002'),
                                                                  ('MRI',          'Block B - First Floor',  '9800000003'),
                                                                  ('CT_SCAN',      'Block B - Second Floor', '9800000004'),
                                                                  ('SONOGRAPHY',   'Block C - Ground Floor', '9800000005'),
                                                                  ('LAB',          'Block A - First Floor',  '9800000006');

-- ------------------------------------------------------------
-- 8. STAFF
-- ------------------------------------------------------------
INSERT INTO staff (full_name, email, phone, role, shift, department_id, centre_id, joining_date, salary) VALUES
                                                                                                             ('Sita Devi',    'sita@hospital.com',    '9700000001', 'NURSE',          'MORNING', 1,    NULL, '2020-01-01', 35000.00),
                                                                                                             ('Ramkumar B',   'ramkumar@hospital.com','9700000002', 'WARD_BOY',       'EVENING', 4,    NULL, '2021-05-01', 20000.00),
                                                                                                             ('Suresh Guard', 'suresh@hospital.com',  '9700000003', 'SECURITY_GUARD', 'NIGHT',   NULL, NULL, '2019-08-01', 18000.00),
                                                                                                             ('Meena House',  'meena@hospital.com',   '9700000004', 'HOUSEKEEPING',   'MORNING', NULL, NULL, '2022-02-01', 16000.00),
                                                                                                             ('Ravi Tech',    'ravi@hospital.com',    '9700000005', 'TECHNICIAN',     'MORNING', NULL, 3,    '2020-06-01', 40000.00),
                                                                                                             ('Pooja Tech',   'pooja@hospital.com',   '9700000006', 'TECHNICIAN',     'EVENING', NULL, 2,    '2021-09-01', 38000.00),
                                                                                                             ('Anita Nurse',  'anita@hospital.com',   '9700000007', 'NURSE',          'NIGHT',   2,    NULL, '2023-01-01', 34000.00),
                                                                                                             ('Deepak Tech',  'deepak@hospital.com',  '9700000008', 'TECHNICIAN',     'MORNING', NULL, 4,    '2022-11-01', 42000.00);

-- ------------------------------------------------------------
-- 9. APPOINTMENT
-- ------------------------------------------------------------
INSERT INTO appointment (patient_id, doctor_id, department_id, appointment_date, appointment_time, reason, status) VALUES
                                                                                                                       (1,  1, 4, '2025-02-01', '09:00:00', 'Chest pain checkup',        'COMPLETED'),
                                                                                                                       (2,  1, 4, '2025-02-02', '10:00:00', 'Severe headache',           'REFERRED'),
                                                                                                                       (3,  1, 4, '2025-01-20', '11:00:00', 'Knee pain',                 'COMPLETED'),
                                                                                                                       (4,  7, 4, '2025-02-05', '09:30:00', 'Fever and cold',            'COMPLETED'),
                                                                                                                       (5,  1, 4, '2025-02-03', '14:00:00', 'Cancer follow-up',          'REFERRED'),
                                                                                                                       (6,  7, 4, '2025-02-06', '10:30:00', 'Skin rash consultation',    'COMPLETED'),
                                                                                                                       (7,  1, 4, '2025-02-04', '11:30:00', 'Irregular periods',         'REFERRED'),
                                                                                                                       (8,  7, 4, '2025-02-07', '15:00:00', 'Back pain',                 'COMPLETED'),
                                                                                                                       (9,  1, 4, '2025-02-05', '08:30:00', 'Heart palpitations',        'REFERRED'),
                                                                                                                       (10, 1, 4, '2025-02-05', '09:30:00', 'Stroke symptoms',           'REFERRED'),
                                                                                                                       (11, 7, 4, '2025-02-06', '10:00:00', 'Fracture left leg',         'REFERRED'),
                                                                                                                       (12, 1, 4, '2025-02-06', '11:00:00', 'Diabetes checkup',          'COMPLETED'),
                                                                                                                       (13, 1, 4, '2025-02-06', '12:00:00', 'Breast cancer screening',   'REFERRED'),
                                                                                                                       (14, 7, 4, '2025-02-07', '09:00:00', 'Acne treatment',            'COMPLETED'),
                                                                                                                       (15, 7, 4, '2025-02-07', '10:00:00', 'Pregnancy checkup',         'REFERRED'),
                                                                                                                       (16, 7, 4, '2025-02-07', '11:00:00', 'Spine surgery follow-up',   'REFERRED'),
                                                                                                                       (17, 1, 4, '2025-02-08', '09:00:00', 'Migraine',                  'REFERRED'),
                                                                                                                       (18, 1, 4, '2025-02-08', '10:00:00', 'Cardiac bypass follow-up',  'REFERRED'),
                                                                                                                       (19, 7, 4, '2025-02-08', '11:00:00', 'Thyroid issues',            'COMPLETED'),
                                                                                                                       (20, 7, 4, '2025-02-08', '12:00:00', 'Epilepsy treatment',        'REFERRED');

-- ------------------------------------------------------------
-- 10. VISIT  (one visit per appointment)
-- ------------------------------------------------------------
INSERT INTO visit (patient_id, doctor_id, appointment_id, visit_type, visit_date, status) VALUES
                                                                                              (1,  1, 1,  'OPD',       '2025-02-01', 'CLOSED'),
                                                                                              (2,  1, 2,  'IPD',       '2025-02-02', 'OPEN'),
                                                                                              (3,  1, 3,  'OPD',       '2025-01-20', 'CLOSED'),
                                                                                              (4,  7, 4,  'OPD',       '2025-02-05', 'CLOSED'),
                                                                                              (5,  1, 5,  'IPD',       '2025-02-03', 'OPEN'),
                                                                                              (6,  7, 6,  'OPD',       '2025-02-06', 'CLOSED'),
                                                                                              (7,  1, 7,  'IPD',       '2025-02-04', 'OPEN'),
                                                                                              (8,  7, 8,  'OPD',       '2025-02-07', 'CLOSED'),
                                                                                              (9,  1, 9,  'IPD',       '2025-02-05', 'OPEN'),
                                                                                              (10, 1, 10, 'EMERGENCY', '2025-02-05', 'OPEN'),
                                                                                              (11, 7, 11, 'IPD',       '2025-02-06', 'OPEN'),
                                                                                              (12, 1, 12, 'OPD',       '2025-02-06', 'CLOSED'),
                                                                                              (13, 1, 13, 'IPD',       '2025-02-06', 'OPEN'),
                                                                                              (14, 7, 14, 'OPD',       '2025-02-07', 'CLOSED'),
                                                                                              (15, 7, 15, 'IPD',       '2025-02-07', 'OPEN'),
                                                                                              (16, 7, 16, 'IPD',       '2025-02-07', 'OPEN'),
                                                                                              (17, 1, 17, 'OPD',       '2025-02-08', 'OPEN'),
                                                                                              (18, 1, 18, 'IPD',       '2025-02-08', 'OPEN'),
                                                                                              (19, 7, 19, 'OPD',       '2025-02-08', 'CLOSED'),
                                                                                              (20, 7, 20, 'EMERGENCY', '2025-02-08', 'OPEN');

-- ------------------------------------------------------------
-- 11. CONSULTATION
-- ------------------------------------------------------------
INSERT INTO consultation (visit_id, patient_id, general_doctor_id, decision, diagnosis_notes, referred_specialist_id, referred_dept_id) VALUES
                                                                                                                                            (1,  1,  1, 'SERIOUS', 'Chest pain, ECG abnormal. Refer to cardiologist.',        2,  1),
                                                                                                                                            (2,  2,  1, 'SERIOUS', 'Severe headache, possible neurological issue.',            3,  2),
                                                                                                                                            (3,  3,  1, 'MINOR',   'Minor knee strain. Rest and medicine advised.',            NULL, NULL),
                                                                                                                                            (4,  4,  7, 'MINOR',   'Viral fever. Prescribed paracetamol.',                     NULL, NULL),
                                                                                                                                            (5,  5,  1, 'SERIOUS', 'Cancer follow-up. Refer to oncologist.',                   5,  5),
                                                                                                                                            (6,  6,  7, 'MINOR',   'Mild skin allergy. Prescribed antihistamine.',             NULL, NULL),
                                                                                                                                            (7,  7,  1, 'SERIOUS', 'Irregular periods with pain. Refer to gynecologist.',      6,  6),
                                                                                                                                            (8,  8,  7, 'MINOR',   'Muscle back pain. Painkiller and rest advised.',           NULL, NULL),
                                                                                                                                            (9,  9,  1, 'SERIOUS', 'Palpitations with irregular ECG. Refer to cardiologist.', 2,  1),
                                                                                                                                            (10, 10, 1, 'SERIOUS', 'Stroke symptoms. Refer to neurologist.',                   10, 2),
                                                                                                                                            (11, 11, 7, 'SERIOUS', 'Fracture confirmed on X-ray. Refer to orthopedic.',        9,  3),
                                                                                                                                            (12, 12, 1, 'MINOR',   'Diabetes under control. Continue medication.',             NULL, NULL),
                                                                                                                                            (13, 13, 1, 'SERIOUS', 'Lump detected. Refer to oncologist for biopsy.',           5,  5),
                                                                                                                                            (14, 14, 7, 'MINOR',   'Mild acne. Topical cream prescribed.',                     NULL, NULL),
                                                                                                                                            (15, 15, 7, 'SERIOUS', 'High risk pregnancy. Refer to gynecologist.',              6,  6),
                                                                                                                                            (16, 16, 7, 'SERIOUS', 'Post spine surgery pain. Refer to orthopedic.',            9,  3),
                                                                                                                                            (17, 17, 1, 'SERIOUS', 'Chronic migraine. Refer to neurologist.',                  10, 2),
                                                                                                                                            (18, 18, 1, 'SERIOUS', 'Post bypass checkup. Refer to cardiologist.',              2,  1),
                                                                                                                                            (19, 19, 7, 'MINOR',   'Thyroid levels slightly high. Medication adjusted.',       NULL, NULL),
                                                                                                                                            (20, 20, 7, 'SERIOUS', 'Epilepsy with recent seizures. Refer to neurologist.',     10, 2);

-- ------------------------------------------------------------
-- 12. PRESCRIPTION  (only MINOR cases)
-- ------------------------------------------------------------
INSERT INTO prescription (visit_id, consultation_id, patient_id, doctor_id, medicine_name, dosage, frequency, duration_days, notes) VALUES
                                                                                                                                        (3,  3,  3,  1, 'Ibuprofen',      '400mg',  'Twice a day',   5,  'After meals'),
                                                                                                                                        (3,  3,  3,  1, 'Calcium',        '500mg',  'Once a day',    30, 'With milk'),
                                                                                                                                        (4,  4,  4,  7, 'Paracetamol',    '500mg',  'Thrice a day',  3,  'After meals'),
                                                                                                                                        (4,  4,  4,  7, 'Cetirizine',     '10mg',   'Once at night', 5,  'Before sleep'),
                                                                                                                                        (6,  6,  6,  7, 'Antihistamine',  '25mg',   'Once a day',    7,  'After breakfast'),
                                                                                                                                        (6,  6,  6,  7, 'Moisturizer',    'Apply',  'Twice a day',   14, 'External use only'),
                                                                                                                                        (8,  8,  8,  7, 'Diclofenac',     '50mg',   'Twice a day',   5,  'After meals'),
                                                                                                                                        (8,  8,  8,  7, 'Muscle Relaxant','10mg',   'Once at night', 5,  'Before sleep'),
                                                                                                                                        (12, 12, 12, 1, 'Metformin',      '500mg',  'Twice a day',   30, 'After meals'),
                                                                                                                                        (12, 12, 12, 1, 'Vitamin D',      '1000IU', 'Once a day',    30, 'With breakfast'),
                                                                                                                                        (14, 14, 14, 7, 'Clindamycin',    'Apply',  'Twice a day',   14, 'Affected area only'),
                                                                                                                                        (14, 14, 14, 7, 'Benzoyl Gel',    'Apply',  'Once at night', 14, 'Thin layer only'),
                                                                                                                                        (19, 19, 19, 7, 'Levothyroxine',  '50mcg',  'Once a day',    30, 'Empty stomach'),
                                                                                                                                        (19, 19, 19, 7, 'Calcium',        '500mg',  'Once a day',    30, 'After lunch');

-- ------------------------------------------------------------
-- 13. DIAGNOSIS REQUEST
-- ------------------------------------------------------------
INSERT INTO diagnosis_request (visit_id, consultation_id, patient_id, centre_id, doctor_id, technician_id, test_date, result, report_file_url, status) VALUES
                                                                                                                                                           (1,  1,  1,  6, 2,  NULL, '2025-02-01 12:00:00', 'ECG shows arrhythmia',        '/reports/p1_ecg.pdf',   'COMPLETED'),
                                                                                                                                                           (1,  1,  1,  3, 2,  5,    '2025-02-01 14:00:00', 'MRI normal',                  '/reports/p1_mri.pdf',   'COMPLETED'),
                                                                                                                                                           (2,  2,  2,  4, 3,  8,    '2025-02-02 11:00:00', 'CT scan shows mild bleeding', '/reports/p2_ct.pdf',    'COMPLETED'),
                                                                                                                                                           (5,  5,  5,  1, 5,  NULL, '2025-02-03 15:00:00', NULL,                          NULL,                    'PENDING'),
                                                                                                                                                           (5,  5,  5,  3, 5,  5,    '2025-02-03 16:00:00', NULL,                          NULL,                    'IN_PROGRESS'),
                                                                                                                                                           (7,  7,  7,  5, 6,  NULL, '2025-02-04 13:00:00', 'Sonography shows cyst',       '/reports/p7_sono.pdf',  'COMPLETED'),
                                                                                                                                                           (9,  9,  9,  6, 2,  NULL, '2025-02-05 11:00:00', 'ECG shows irregular rhythm',  '/reports/p9_ecg.pdf',   'COMPLETED'),
                                                                                                                                                           (10, 10, 10, 4, 10, 8,    '2025-02-05 12:00:00', 'CT shows ischemic region',    '/reports/p10_ct.pdf',   'COMPLETED'),
                                                                                                                                                           (11, 11, 11, 2, 9,  6,    '2025-02-06 09:00:00', 'X-ray confirms fracture',     '/reports/p11_xray.pdf', 'COMPLETED'),
                                                                                                                                                           (13, 13, 13, 1, 5,  NULL, '2025-02-06 13:00:00', NULL,                          NULL,                    'PENDING'),
                                                                                                                                                           (15, 15, 15, 5, 6,  NULL, '2025-02-07 11:00:00', 'Sonography normal',           '/reports/p15_sono.pdf', 'COMPLETED'),
                                                                                                                                                           (16, 16, 16, 2, 9,  6,    '2025-02-07 12:00:00', 'X-ray shows screw shift',     '/reports/p16_xray.pdf', 'COMPLETED'),
                                                                                                                                                           (17, 17, 17, 3, 10, 5,    '2025-02-08 10:00:00', 'MRI shows no lesion',         '/reports/p17_mri.pdf',  'COMPLETED'),
                                                                                                                                                           (18, 18, 18, 6, 2,  NULL, '2025-02-08 11:00:00', 'ECG stable post bypass',      '/reports/p18_ecg.pdf',  'COMPLETED'),
                                                                                                                                                           (20, 20, 20, 3, 10, 5,    '2025-02-08 13:00:00', NULL,                          NULL,                    'IN_PROGRESS');

-- ------------------------------------------------------------
-- 14. SURGERY
-- ------------------------------------------------------------
INSERT INTO surgery (visit_id, patient_id, consultation_id, diagnosis_request_id, performed_by, assisted_by, department_id, bed_allotment_id, surgery_type, surgery_date, duration_minutes, operation_theatre, outcome, post_op_notes) VALUES
                                                                                                                                                                                                                                           (1,  1,  1,  1,  2, 1, 1, 1,  'Cardiac Ablation',         '2025-02-03 08:00:00', 120, 'OT-1', 'SUCCESSFUL',   'Patient stable post surgery'),
                                                                                                                                                                                                                                           (2,  2,  2,  3,  3, 1, 2, 2,  'Brain Clot Removal',       '2025-02-04 09:00:00', 180, 'OT-2', 'COMPLICATIONS','Under observation in ICU'),
                                                                                                                                                                                                                                           (7,  7,  7,  6,  6, 1, 6, 5,  'Cyst Removal',             '2025-02-05 10:00:00', 90,  'OT-3', 'SUCCESSFUL',   'Recovered well'),
                                                                                                                                                                                                                                           (9,  9,  9,  7,  2, 1, 1, 6,  'Cardiac Catheterization',  '2025-02-06 10:00:00', 90,  'OT-1', 'SUCCESSFUL',   'Stent placed successfully'),
                                                                                                                                                                                                                                           (11, 11, 11, 9,  9, 7, 3, 8,  'Tibia Fracture Fixation',  '2025-02-07 08:00:00', 150, 'OT-2', 'SUCCESSFUL',   'Cast applied, rest 6 weeks'),
                                                                                                                                                                                                                                           (16, 16, 16, 12, 9, 7, 3, 11, 'Spinal Re-fixation',       '2025-02-08 09:00:00', 200, 'OT-3', 'IN_PROGRESS',  NULL);

-- ------------------------------------------------------------
-- 15. BILL
-- ------------------------------------------------------------
INSERT INTO bill (visit_id, patient_id, insurance_id, total_amount, insurance_amount, status) VALUES
                                                                                                  (1,  1,  1,  85000.00,  65000.00, 'PAID'),
                                                                                                  (2,  2,  2,  120000.00, 70000.00, 'PARTIAL'),
                                                                                                  (3,  3,  NULL, 2000.00,  0.00,   'PAID'),
                                                                                                  (4,  4,  3,    500.00,   0.00,   'PAID'),
                                                                                                  (5,  5,  5,  95000.00,  95000.00,'PENDING'),
                                                                                                  (6,  6,  NULL, 1500.00,  0.00,   'PAID'),
                                                                                                  (7,  7,  7,  60000.00,  50000.00,'PARTIAL'),
                                                                                                  (8,  8,  NULL, 1000.00,  0.00,   'PAID'),
                                                                                                  (9,  9,  9,  75000.00,  50000.00,'PAID'),
                                                                                                  (10, 10, 10, 110000.00, 70000.00,'PARTIAL'),
                                                                                                  (11, 11, NULL,45000.00,  0.00,   'PAID'),
                                                                                                  (12, 12, 8,    800.00,   0.00,   'PAID'),
                                                                                                  (13, 13, 14,  90000.00,  80000.00,'PENDING'),
                                                                                                  (14, 14, NULL, 1200.00,  0.00,   'PAID'),
                                                                                                  (15, 15, 15, 35000.00,  25000.00,'PARTIAL'),
                                                                                                  (16, 16, 11, 90000.00,  60000.00,'PARTIAL'),
                                                                                                  (17, 17, NULL, 5000.00,  0.00,   'PAID'),
                                                                                                  (18, 18, 12, 55000.00,  35000.00,'PAID'),
                                                                                                  (19, 19, NULL, 1500.00,  0.00,   'PAID'),
                                                                                                  (20, 20, 13, 80000.00,  35000.00,'PENDING');

-- ------------------------------------------------------------
-- 16. PAYMENT
-- ------------------------------------------------------------
INSERT INTO payment (bill_id, amount, payment_mode, transaction_reference, paid_at) VALUES
                                                                                        (1,  20000.00,  'CASH',       NULL,         '2025-02-03 10:00:00'),
                                                                                        (1,  65000.00,  'INSURANCE',  'INS-PAY-001','2025-02-03 11:00:00'),
                                                                                        (2,  50000.00,  'CARD',       'TXN-001',    '2025-02-05 09:00:00'),
                                                                                        (3,  2000.00,   'UPI',        'UPI-001',    '2025-01-28 12:00:00'),
                                                                                        (4,  500.00,    'CASH',       NULL,         '2025-02-05 10:00:00'),
                                                                                        (6,  1500.00,   'UPI',        'UPI-002',    '2025-02-06 11:00:00'),
                                                                                        (7,  10000.00,  'CARD',       'TXN-002',    '2025-02-06 12:00:00'),
                                                                                        (8,  1000.00,   'CASH',       NULL,         '2025-02-07 16:00:00'),
                                                                                        (9,  25000.00,  'CASH',       NULL,         '2025-02-07 10:00:00'),
                                                                                        (9,  50000.00,  'INSURANCE',  'INS-PAY-002','2025-02-07 11:00:00'),
                                                                                        (10, 40000.00,  'NETBANKING', 'NET-001',    '2025-02-07 12:00:00'),
                                                                                        (11, 45000.00,  'UPI',        'UPI-003',    '2025-02-08 09:00:00'),
                                                                                        (12, 800.00,    'CASH',       NULL,         '2025-02-08 10:00:00'),
                                                                                        (14, 1200.00,   'UPI',        'UPI-004',    '2025-02-08 11:00:00'),
                                                                                        (15, 10000.00,  'CARD',       'TXN-003',    '2025-02-08 12:00:00'),
                                                                                        (16, 30000.00,  'NETBANKING', 'NET-002',    '2025-02-08 13:00:00'),
                                                                                        (17, 5000.00,   'CASH',       NULL,         '2025-02-08 14:00:00'),
                                                                                        (18, 20000.00,  'CARD',       'TXN-004',    '2025-02-09 09:00:00'),
                                                                                        (19, 1500.00,   'UPI',        'UPI-005',    '2025-02-09 10:00:00');

-- ------------------------------------------------------------
-- 17. AUDIT LOG  (sample entries)
-- ------------------------------------------------------------
INSERT INTO audit_log (user_id, user_role, action, table_name, record_id, old_value, new_value, description, ip_address) VALUES
                                                                                                                             (1, 'RECEPTIONIST', 'INSERT', 'patient',     1,  NULL,        'new record', 'New patient Ananya Sharma registered',      '192.168.1.10'),
                                                                                                                             (1, 'RECEPTIONIST', 'INSERT', 'appointment', 1,  NULL,        'new record', 'Appointment booked for Ananya Sharma',      '192.168.1.10'),
                                                                                                                             (2, 'DOCTOR',       'INSERT', 'consultation',1,  NULL,        'new record', 'Consultation created by Dr. Ramesh Mehra',  '192.168.1.11'),
                                                                                                                             (2, 'DOCTOR',       'UPDATE', 'patient',     1,  'OUTPATIENT','ADMITTED',   'Patient status changed to ADMITTED',        '192.168.1.11'),
                                                                                                                             (3, 'DOCTOR',       'INSERT', 'diagnosis_request', 1, NULL,   'new record', 'ECG test ordered for patient 1',            '192.168.1.12'),
                                                                                                                             (4, 'TECHNICIAN',   'UPDATE', 'diagnosis_request', 1, 'PENDING','COMPLETED','ECG test result updated',                   '192.168.1.13'),
                                                                                                                             (2, 'DOCTOR',       'INSERT', 'surgery',     1,  NULL,        'new record', 'Surgery scheduled for Ananya Sharma',       '192.168.1.11'),
                                                                                                                             (1, 'RECEPTIONIST', 'INSERT', 'bill',        1,  NULL,        'new record', 'Bill generated for visit 1',                '192.168.1.10'),
                                                                                                                             (1, 'RECEPTIONIST', 'INSERT', 'payment',     1,  NULL,        'new record', 'Payment of 20000 received via CASH',        '192.168.1.10'),
                                                                                                                             (5, 'ADMIN',        'LOGIN',  'system',      NULL, NULL,      NULL,         'Admin logged in',                           '192.168.1.1'),
                                                                                                                             (5, 'ADMIN',        'VIEW',   'patient',     2,  NULL,        NULL,         'Admin viewed patient Rahul Verma record',   '192.168.1.1'),
                                                                                                                             (5, 'ADMIN',        'LOGOUT', 'system',      NULL, NULL,      NULL,         'Admin logged out',                          '192.168.1.1');


-- ============================================================
